package th.ac.ku.eng.kps.cpe.lab1.model;

public class BookStore {

    private String isbn;
    private String title;
    private String author;
    private String catagory;
    private Integer year;
    private Byte edition;
    private Double price;
    
    
    private String[] additionalAuthors = {};
    private String[] additionalCategories = {};
    private String language;
    
    
	public String[] getAdditionalAuthors() {
		return additionalAuthors;
	}
	public void setAdditionalAuthors(String[] additionalAuthors) {
		this.additionalAuthors = additionalAuthors;
	}
	public String[] getAdditionalCategories() {
		return additionalCategories;
	}
	public void setAdditionalCategories(String[] additionalCategories) {
		this.additionalCategories = additionalCategories;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getCatagory() {
		return catagory;
	}
	public void setCatagory(String catagory) {
		this.catagory = catagory;
	}
	public Integer getYear() {
		return year;
	}
	public void setYear(Integer year) {
		this.year = year;
	}
	public Byte getEdition() {
		return edition;
	}
	public void setEdition(Byte edition) {
		this.edition = edition;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}

}