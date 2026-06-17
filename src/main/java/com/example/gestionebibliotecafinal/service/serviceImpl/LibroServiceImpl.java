package com.example.gestionebibliotecafinal.service.serviceImpl;

import com.example.gestionebibliotecafinal.dto.LibroDTO;
import com.example.gestionebibliotecafinal.entity.Libro;
import com.example.gestionebibliotecafinal.error.DatiNonValidiException;
import com.example.gestionebibliotecafinal.error.RisorsaNonTrovataException;
import com.example.gestionebibliotecafinal.repository.LibroRepository;
import com.example.gestionebibliotecafinal.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public List<LibroDTO> getAll() {
        return libroRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public String create(LibroDTO dto) {
        validaLibro(dto);
        controllaIsbnUnivoco(dto.getIsbn(), null);
        Libro libro = convertToEntity(dto);
        Libro libroSalvato = libroRepository.save(libro);
        return "Libro aggiunto con successo:\n"
                + "[id=" + libroSalvato.getId() + ",\n"
                + " titolo=" + libroSalvato.getTitolo() + ",\n"
                + " autore=" + libroSalvato.getAutore() + ",\n"
                + " isbn=" + libroSalvato.getIsbn() + ",\n"
                + " categoria=" + libroSalvato.getCategoria() + ",\n"
                + " annoPubblicazione=" + libroSalvato.getAnnoPubblicazione() + ",\n"
                + " prezzo=" + libroSalvato.getPrezzo() + "]";
    }


    @Override
    public LibroDTO getById(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Nessun Libro con id: " + id));
        return convertToDTO(libro);
    }

    @Override
    public String deleteById(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Nessun Libro trovato con id: " + id));
        libroRepository.delete(libro);
        return "Libro con id " + id + " eliminato con successo";
    }

    @Override
    public String modify(Long id, LibroDTO dto) {
        validaLibro(dto);
        controllaIsbnUnivoco(dto.getIsbn(), id);
        Libro libroEsistente = libroRepository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Nessun Libro trovato con id: " + id));

        libroEsistente.setTitolo(dto.getTitolo());
        libroEsistente.setAutore(dto.getAutore());
        libroEsistente.setIsbn(dto.getIsbn());
        libroEsistente.setCategoria(dto.getCategoria());
        libroEsistente.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libroEsistente.setPrezzo(dto.getPrezzo());

        libroRepository.save(libroEsistente);
        return "Libro con id " + id + " modificato con successo";
    }

    @Override
    public LibroDTO getByIsbn(String isbn) {
        Libro libro = libroRepository.findAll()
                .stream()
                .filter(l -> l.getIsbn().equalsIgnoreCase(isbn))
                .findFirst()
                .orElseThrow(() -> new RisorsaNonTrovataException("Libro non trovato con isbn: " + isbn));
        return convertToDTO(libro);
    }

    @Override
    public List<LibroDTO> getByTitolo(String titolo) {
        List<LibroDTO> risultati = libroRepository.findAll()
                .stream()
                .filter(l -> l.getTitolo().toLowerCase().contains(titolo.toLowerCase()))
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        if (risultati.isEmpty()) {
            throw new RisorsaNonTrovataException("Nessun libro trovato con titolo '" + titolo + "': il libro potrebbe non esistere o il titolo potrebbe essere scritto in modo errato");
        }

        return risultati;
    }

    @Override
    public List<LibroDTO> getByAutore(String autore) {
        List<LibroDTO> risultati = libroRepository.findAll()
                .stream()
                .filter(l -> l.getAutore().toLowerCase().contains(autore.toLowerCase()))
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        if (risultati.isEmpty()) {
            throw new RisorsaNonTrovataException("Nessun libro trovato con autore '" + autore + "': l'autore potrebbe non esistere o il nome potrebbe essere scritto in modo errato");
        }

        return risultati;
    }

    private void validaLibro(LibroDTO dto) {
        if (dto.getTitolo() == null || dto.getTitolo().isBlank()) {
            throw new DatiNonValidiException("Il titolo è obbligatorio");
        }
        if (dto.getAutore() == null || dto.getAutore().isBlank()) {
            throw new DatiNonValidiException("L'autore è obbligatorio");
        }
        if (dto.getIsbn() == null || dto.getIsbn().isBlank()) {
            throw new DatiNonValidiException("L'ISBN è obbligatorio");
        }
        if (dto.getCategoria() == null || dto.getCategoria().isBlank()) {
            throw new DatiNonValidiException("La categoria è obbligatoria");
        }
        if (dto.getAnnoPubblicazione() == null) {
            throw new DatiNonValidiException("L'anno di pubblicazione è obbligatorio");
        }
        if (dto.getAnnoPubblicazione() > Year.now().getValue()) {
            throw new DatiNonValidiException("L'anno di pubblicazione non può essere futuro");
        }
        if (dto.getPrezzo() == null) {
            throw new DatiNonValidiException("Il prezzo è obbligatorio");
        }
        if (dto.getPrezzo() <= 0) {
            throw new DatiNonValidiException("Il prezzo deve essere maggiore di zero");
        }
    }

    private void controllaIsbnUnivoco(String isbn, Long idEscluso) {
        boolean esiste = libroRepository.findAll()
                .stream()
                .anyMatch(l -> l.getIsbn().equalsIgnoreCase(isbn) && !l.getId().equals(idEscluso));

        if (esiste) {
            throw new DatiNonValidiException("Esiste già un libro con isbn: " + isbn);
        }
    }

    private LibroDTO convertToDTO(Libro libro) {
        LibroDTO dto = new LibroDTO();
        dto.setId(libro.getId());
        dto.setTitolo(libro.getTitolo());
        dto.setAutore(libro.getAutore());
        dto.setIsbn(libro.getIsbn());
        dto.setCategoria(libro.getCategoria());
        dto.setAnnoPubblicazione(libro.getAnnoPubblicazione());
        dto.setPrezzo(libro.getPrezzo());
        return dto;
    }

    private Libro convertToEntity(LibroDTO dto) {
        Libro libro = new Libro();
        libro.setTitolo(dto.getTitolo());
        libro.setAutore(dto.getAutore());
        libro.setIsbn(dto.getIsbn());
        libro.setCategoria(dto.getCategoria());
        libro.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libro.setPrezzo(dto.getPrezzo());
        return libro;
    }

}