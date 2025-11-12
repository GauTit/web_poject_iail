package fr.ema.ceris.projet.service;

import fr.ema.ceris.projet.dto.CommentaireDTO;
import fr.ema.ceris.projet.dto.CreateCommentaireDTO;
import fr.ema.ceris.projet.exception.BadRequestException;
import fr.ema.ceris.projet.exception.ResourceNotFoundException;
import fr.ema.ceris.projet.model.Commentaire;
import fr.ema.ceris.projet.model.Post;
import fr.ema.ceris.projet.model.Utilisateur;
import fr.ema.ceris.projet.repository.CommentaireRepository;
import fr.ema.ceris.projet.repository.LikeRepository;
import fr.ema.ceris.projet.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service pour gérer les commentaires
 */
@Service
public class CommentaireService {

    @Autowired
    private CommentaireRepository commentaireRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private AuthService authService;

    /**
     * Crée un nouveau commentaire sur un post ou en réponse à un commentaire
     */
    @Transactional
    public CommentaireDTO createCommentaire(CreateCommentaireDTO createDTO) {
        Utilisateur currentUser = authService.getCurrentUser();

        Post post = postRepository.findById(createDTO.getPostId())
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", createDTO.getPostId()));

        Commentaire commentaire = new Commentaire(createDTO.getContenu(), currentUser);
        commentaire.setPost(post);

        // Si c'est une réponse à un commentaire
        if (createDTO.getParentCommentaireId() != null) {
            Commentaire parentCommentaire = commentaireRepository.findById(createDTO.getParentCommentaireId())
                    .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", createDTO.getParentCommentaireId()));
            commentaire.setParentCommentaire(parentCommentaire);
        }

        commentaire = commentaireRepository.save(commentaire);

        // Mettre à jour les statistiques de l'école propriétaire du post
        if (post.getProprietaire().getStatistiques() != null) {
            post.getProprietaire().getStatistiques().incrementerCommentaires();
        }

        return convertToDTO(commentaire, currentUser);
    }

    /**
     * Récupère tous les commentaires de premier niveau d'un post
     */
    public List<CommentaireDTO> getCommentairesByPost(UUID postId) {
        Utilisateur currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", postId));

        List<Commentaire> commentaires = commentaireRepository.findTopLevelCommentsByPost(post);
        return commentaires.stream()
                .map(commentaire -> convertToDTOWithReplies(commentaire, currentUser))
                .collect(Collectors.toList());
    }

    /**
     * Récupère un commentaire par son ID
     */
    public CommentaireDTO getCommentaireById(UUID id) {
        Utilisateur currentUser = authService.getCurrentUser();
        Commentaire commentaire = commentaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", id));

        return convertToDTOWithReplies(commentaire, currentUser);
    }

    /**
     * Met à jour un commentaire
     */
    @Transactional
    public CommentaireDTO updateCommentaire(UUID id, String nouveauContenu) {
        Utilisateur currentUser = authService.getCurrentUser();
        Commentaire commentaire = commentaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", id));

        // Vérifier que l'utilisateur est l'auteur du commentaire
        if (!commentaire.getAuteur().getId().equals(currentUser.getId())) {
            throw new BadRequestException("Vous n'êtes pas autorisé à modifier ce commentaire");
        }

        commentaire.edit(nouveauContenu);
        commentaire = commentaireRepository.save(commentaire);

        return convertToDTO(commentaire, currentUser);
    }

    /**
     * Supprime un commentaire
     */
    @Transactional
    public void deleteCommentaire(UUID id) {
        Utilisateur currentUser = authService.getCurrentUser();
        Commentaire commentaire = commentaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commentaire", "id", id));

        // Vérifier que l'utilisateur est l'auteur du commentaire ou un admin
        if (!commentaire.getAuteur().getId().equals(currentUser.getId()) &&
            !currentUser.getRole().name().equals("ADMIN")) {
            throw new BadRequestException("Vous n'êtes pas autorisé à supprimer ce commentaire");
        }

        // Mettre à jour les statistiques avant de supprimer
        Post post = commentaire.getPost();
        if (post != null && post.getProprietaire().getStatistiques() != null) {
            post.getProprietaire().getStatistiques().decrementerCommentaires();
        }

        commentaireRepository.delete(commentaire);
    }

    /**
     * Convertit un Commentaire en CommentaireDTO
     */
    private CommentaireDTO convertToDTO(Commentaire commentaire, Utilisateur currentUser) {
        CommentaireDTO dto = new CommentaireDTO();
        dto.setId(commentaire.getId());
        dto.setContenu(commentaire.getContenu());
        dto.setDate(commentaire.getDate());
        dto.setAuteurId(commentaire.getAuteur().getId());
        dto.setAuteurUsername(commentaire.getAuteur().getUsername());

        if (commentaire.getPost() != null) {
            dto.setPostId(commentaire.getPost().getId());
        }
        if (commentaire.getParentCommentaire() != null) {
            dto.setParentCommentaireId(commentaire.getParentCommentaire().getId());
        }

        dto.setNombreLikes(commentaire.getLikes().size());

        // Vérifier si l'utilisateur actuel a liké ce commentaire
        boolean isLiked = likeRepository.existsByAuteurAndCommentaire(currentUser, commentaire);
        dto.setLikedByCurrentUser(isLiked);

        return dto;
    }

    /**
     * Convertit un Commentaire en CommentaireDTO avec ses réponses (récursif)
     */
    private CommentaireDTO convertToDTOWithReplies(Commentaire commentaire, Utilisateur currentUser) {
        CommentaireDTO dto = convertToDTO(commentaire, currentUser);

        // Récupérer et convertir les réponses
        List<Commentaire> reponses = commentaireRepository.findRepliesByParentId(commentaire.getId());
        List<CommentaireDTO> reponsesDTO = reponses.stream()
                .map(reponse -> convertToDTOWithReplies(reponse, currentUser))
                .collect(Collectors.toList());
        dto.setReponses(reponsesDTO);

        return dto;
    }
}
