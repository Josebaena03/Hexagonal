package miHexagonal.core.driven_ports;

import miHexagonal.core.domain.Book;

public interface BookService {
	Book getBook(Long id);
}
