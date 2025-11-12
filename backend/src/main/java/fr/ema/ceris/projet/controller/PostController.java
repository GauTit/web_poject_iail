package fr.ema.ceris.projet.controller;

import fr.ema.ceris.projet.dto.CreatePostDTO;
import fr.ema.ceris.projet.dto.PostDTO;
import fr.ema.ceris.projet.dto.UpdatePostDTO;
import fr.ema.ceris.projet.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Contrôleur pour gérer les posts
 */
@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "http://localhost:3000")
public class PostController {

    @Autowired
    private PostService postService;

    /**
     * Créer un nouveau post (réservé aux écoles)
     * POST /api/posts
     */
    @PostMapping
    @PreAuthorize("hasRole('ECOLE')")
    public ResponseEntity<PostDTO> createPost(@Valid @RequestBody CreatePostDTO createPostDTO) {
        PostDTO post = postService.createPost(createPostDTO);
        return new ResponseEntity<>(post, HttpStatus.CREATED);
    }

    /**
     * Récupérer tous les posts (feed)
     * GET /api/posts
     */
    @GetMapping
    public ResponseEntity<List<PostDTO>> getAllPosts() {
        List<PostDTO> posts = postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    /**
     * Récupérer tous les posts avec pagination
     * GET /api/posts/page?page=0&size=10&sortBy=date
     */
    @GetMapping("/page")
    public ResponseEntity<Page<PostDTO>> getAllPostsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "date") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<PostDTO> posts = postService.getAllPosts(pageable);
        return ResponseEntity.ok(posts);
    }

    /**
     * Récupérer les posts triés par popularité
     * GET /api/posts/popular?page=0&size=10
     */
    @GetMapping("/popular")
    public ResponseEntity<Page<PostDTO>> getPopularPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<PostDTO> posts = postService.getPostsByPopularity(pageable);
        return ResponseEntity.ok(posts);
    }

    /**
     * Récupérer un post par ID
     * GET /api/posts/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable UUID id) {
        PostDTO post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    /**
     * Récupérer les posts d'une école spécifique
     * GET /api/posts/ecole/{ecoleId}
     */
    @GetMapping("/ecole/{ecoleId}")
    public ResponseEntity<List<PostDTO>> getPostsByEcole(@PathVariable UUID ecoleId) {
        List<PostDTO> posts = postService.getPostsByEcoleId(ecoleId);
        return ResponseEntity.ok(posts);
    }

    /**
     * Rechercher des posts par mot-clé
     * GET /api/posts/search?keyword=...
     */
    @GetMapping("/search")
    public ResponseEntity<List<PostDTO>> searchPosts(@RequestParam String keyword) {
        List<PostDTO> posts = postService.searchPosts(keyword);
        return ResponseEntity.ok(posts);
    }

    /**
     * Mettre à jour un post
     * PUT /api/posts/{id}
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ECOLE')")
    public ResponseEntity<PostDTO> updatePost(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePostDTO updatePostDTO) {
        PostDTO post = postService.updatePost(id, updatePostDTO);
        return ResponseEntity.ok(post);
    }

    /**
     * Supprimer un post
     * DELETE /api/posts/{id}
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ECOLE', 'ADMIN')")
    public ResponseEntity<Void> deletePost(@PathVariable UUID id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
