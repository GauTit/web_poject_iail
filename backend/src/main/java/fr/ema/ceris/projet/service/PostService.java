package fr.ema.ceris.projet.service;

import fr.ema.ceris.projet.dto.CreatePostDTO;
import fr.ema.ceris.projet.dto.PostDTO;
import fr.ema.ceris.projet.dto.UpdatePostDTO;
import fr.ema.ceris.projet.exception.BadRequestException;
import fr.ema.ceris.projet.exception.ResourceNotFoundException;
import fr.ema.ceris.projet.model.Ecole;
import fr.ema.ceris.projet.model.Post;
import fr.ema.ceris.projet.model.Utilisateur;
import fr.ema.ceris.projet.repository.LikeRepository;
import fr.ema.ceris.projet.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service pour gérer les posts
 */
@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private AuthService authService;

    /**
     * Crée un nouveau post (réservé aux écoles)
     */
    @Transactional
    public PostDTO createPost(CreatePostDTO createPostDTO) {
        Utilisateur currentUser = authService.getCurrentUser();

        // Vérifier que l'utilisateur est une école
        if (!(currentUser instanceof Ecole)) {
            throw new BadRequestException("Seules les écoles peuvent créer des posts");
        }

        Ecole ecole = (Ecole) currentUser;
        Post post = ecole.createPost(createPostDTO.getTitre(), createPostDTO.getContenu());

        if (createPostDTO.getFichierUrl() != null) {
            post.setFichierUrl(createPostDTO.getFichierUrl());
        }

        post = postRepository.save(post);

        // Mettre à jour les statistiques de l'école
        if (ecole.getStatistiques() != null) {
            ecole.getStatistiques().incrementerPosts();
        }

        return convertToDTO(post, currentUser);
    }

    /**
     * Récupère tous les posts non archivés
     */
    public List<PostDTO> getAllPosts() {
        Utilisateur currentUser = authService.getCurrentUser();
        List<Post> posts = postRepository.findAllNonArchived();
        return posts.stream()
                .map(post -> convertToDTO(post, currentUser))
                .collect(Collectors.toList());
    }

    /**
     * Récupère tous les posts non archivés avec pagination
     */
    public Page<PostDTO> getAllPosts(Pageable pageable) {
        Utilisateur currentUser = getCurrentUserOrNull();
        Page<Post> posts = postRepository.findAllNonArchived(pageable);
        return posts.map(post -> convertToDTO(post, currentUser));
    }

    /**
     * Récupère tous les posts triés par popularité (nombre de likes)
     */
    public Page<PostDTO> getPostsByPopularity(Pageable pageable) {
        Utilisateur currentUser = getCurrentUserOrNull();
        Page<Post> posts = postRepository.findAllOrderByLikesDesc(pageable);
        return posts.map(post -> convertToDTO(post, currentUser));
    }

    /**
     * Récupère un post par son ID
     */
    public PostDTO getPostById(UUID id) {
        Utilisateur currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));

        if (post.getArchives() == 1) {
            throw new ResourceNotFoundException("Post archivé non accessible");
        }

        return convertToDTO(post, currentUser);
    }

    /**
     * Récupère les posts d'une école spécifique
     */
    public List<PostDTO> getPostsByEcoleId(UUID ecoleId) {
        Utilisateur currentUser = authService.getCurrentUser();
        List<Post> posts = postRepository.findByEcoleIdNonArchived(ecoleId);
        return posts.stream()
                .map(post -> convertToDTO(post, currentUser))
                .collect(Collectors.toList());
    }

    /**
     * Recherche des posts par mot-clé
     */
    public List<PostDTO> searchPosts(String keyword) {
        Utilisateur currentUser = authService.getCurrentUser();
        List<Post> posts = postRepository.searchByKeyword(keyword);
        return posts.stream()
                .map(post -> convertToDTO(post, currentUser))
                .collect(Collectors.toList());
    }

    /**
     * Met à jour un post
     */
    @Transactional
    public PostDTO updatePost(UUID id, UpdatePostDTO updatePostDTO) {
        Utilisateur currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));

        // Vérifier que l'utilisateur est le propriétaire du post
        if (!post.getProprietaire().getId().equals(currentUser.getId())) {
            throw new BadRequestException("Vous n'êtes pas autorisé à modifier ce post");
        }

        post.edit(updatePostDTO.getTitre(), updatePostDTO.getContenu());
        post = postRepository.save(post);

        return convertToDTO(post, currentUser);
    }

    /**
     * Supprime un post (soft delete)
     */
    @Transactional
    public void deletePost(UUID id) {
        Utilisateur currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));

        // Vérifier que l'utilisateur est le propriétaire du post ou un admin
        if (!post.getProprietaire().getId().equals(currentUser.getId()) &&
            !currentUser.getRole().name().equals("ADMIN")) {
            throw new BadRequestException("Vous n'êtes pas autorisé à supprimer ce post");
        }

        post.delete(); // Soft delete (archives = 1)
        postRepository.save(post);

        // Mettre à jour les statistiques de l'école
        Ecole ecole = post.getProprietaire();
        if (ecole.getStatistiques() != null) {
            ecole.getStatistiques().decrementerPosts();
        }
    }

    /**
     * Récupère l'utilisateur connecté ou null si non authentifié
     */
    private Utilisateur getCurrentUserOrNull() {
        try {
            return authService.getCurrentUser();
        } catch (Exception e) {
            return null; // Utilisateur non authentifié
        }
    }

    /**
     * Convertit un Post en PostDTO
     */
    private PostDTO convertToDTO(Post post, Utilisateur currentUser) {
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setTitre(post.getTitre());
        dto.setContenu(post.getContenu());
        dto.setDate(post.getDate());
        dto.setFichierUrl(post.getFichierUrl());
        dto.setProprietaireId(post.getProprietaire().getId());
        dto.setProprietaireNom(post.getProprietaire().getNom());
        dto.setProprietaireUsername(post.getProprietaire().getUsername());
        dto.setNombreCommentaires(post.getCommentaires().size());
        dto.setNombreLikes(post.getLikes().size());

        // Vérifier si l'utilisateur actuel a liké ce post (si authentifié)
        boolean isLiked = currentUser != null && likeRepository.existsByAuteurAndPost(currentUser, post);
        dto.setLikedByCurrentUser(isLiked);

        return dto;
    }
}
