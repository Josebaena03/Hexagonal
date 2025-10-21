package miHexagonal.db_driven_adapter.domain;

// 👇 ESTA ES LA LÍNEA CORREGIDA
import miHexagonal.core.domain.Book;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BookEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	@Column(name = "name")
	private String name;

//constructors //getters and setters 

	// Ahora esto funcionará sin problemas
	public Book toBook() {
		return new Book(this.id, this.name);
	}
}