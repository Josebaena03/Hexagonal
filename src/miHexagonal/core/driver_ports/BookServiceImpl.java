package miHexagonal.core.driver_ports; // Considera cambiar el nombre a "core.application" o "core.services"

import miHexagonal.core.domain.Book;
import miHexagonal.core.driven_ports.BookRepository;
// 👇 ¡IMPORTA LA INTERFAZ QUE VAS A IMPLEMENTAR!
import miHexagonal.core.driven_ports.BookService;

// 👇 ¡AQUÍ ESTÁ LA CLAVE! AÑADE "implements BookService"
public class BookServiceImpl implements BookService {
	private BookRepository bookRepository;

	public BookServiceImpl(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	@Override // Es buena práctica añadir esta anotación
	public Book getBook(Long id) {
		return bookRepository.findById(id);
	}
}