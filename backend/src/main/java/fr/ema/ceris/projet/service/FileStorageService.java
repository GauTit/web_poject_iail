package fr.ema.ceris.projet.service;

import fr.ema.ceris.projet.config.FileStorageProperties;
import fr.ema.ceris.projet.exception.BadRequestException;
import fr.ema.ceris.projet.exception.ResourceNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Service pour gérer le stockage de fichiers en local (Windows)
 * Support des images (PNG, JPG, JPEG, GIF) et PDF
 */
@Service
public class FileStorageService {

    private final Path fileStorageLocation;

    public FileStorageService(FileStorageProperties fileStorageProperties) {
        this.fileStorageLocation = Paths.get(fileStorageProperties.getUploadDir())
                .toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new BadRequestException("Impossible de créer le répertoire de stockage des fichiers.");
        }
    }

    /**
     * Stocke un fichier et retourne le nom du fichier stocké
     */
    public String storeFile(MultipartFile file) {
        // Normaliser le nom du fichier
        String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());

        try {
            // Vérifier si le fichier contient des caractères invalides
            if (originalFileName.contains("..")) {
                throw new BadRequestException("Le nom du fichier contient une séquence de chemin invalide : " + originalFileName);
            }

            // Vérifier le type de fichier
            String contentType = file.getContentType();
            if (!isValidFileType(contentType)) {
                throw new BadRequestException("Type de fichier non supporté. Seuls les images (PNG, JPG, JPEG, GIF) et PDF sont acceptés.");
            }

            // Générer un nom de fichier unique avec l'extension originale
            String fileExtension = getFileExtension(originalFileName);
            String fileName = UUID.randomUUID().toString() + fileExtension;

            // Copier le fichier vers le répertoire de destination
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            return fileName;
        } catch (IOException ex) {
            throw new BadRequestException("Impossible de stocker le fichier " + originalFileName + ". Veuillez réessayer.");
        }
    }

    /**
     * Charge un fichier comme Resource
     */
    public Resource loadFileAsResource(String fileName) {
        try {
            Path filePath = this.fileStorageLocation.resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists()) {
                return resource;
            } else {
                throw new ResourceNotFoundException("Fichier non trouvé : " + fileName);
            }
        } catch (MalformedURLException ex) {
            throw new ResourceNotFoundException("Fichier non trouvé : " + fileName);
        }
    }

    /**
     * Supprime un fichier
     */
    public void deleteFile(String fileName) {
        try {
            Path filePath = this.fileStorageLocation.resolve(fileName).normalize();
            Files.deleteIfExists(filePath);
        } catch (IOException ex) {
            throw new BadRequestException("Impossible de supprimer le fichier : " + fileName);
        }
    }

    /**
     * Vérifie si le type de fichier est valide
     */
    private boolean isValidFileType(String contentType) {
        if (contentType == null) {
            return false;
        }
        return contentType.equals("image/png") ||
               contentType.equals("image/jpg") ||
               contentType.equals("image/jpeg") ||
               contentType.equals("image/gif") ||
               contentType.equals("application/pdf");
    }

    /**
     * Extrait l'extension du fichier
     */
    private String getFileExtension(String fileName) {
        if (fileName == null) {
            return "";
        }
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex == -1) ? "" : fileName.substring(dotIndex);
    }
}
