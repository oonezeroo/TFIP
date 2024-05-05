package day26.day26books.service;

import java.util.LinkedList;
import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import day26.day26books.model.Books;
import day26.day26books.repo.LibraryRepo;

@Service
public class LibraryService {

  @Autowired
  private LibraryRepo repo;

  public  List<Books> getAllBooksByTitle(String search) {
 List<Books> listOfBooks = new LinkedList<>();

    for (Document doc : repo.getBooksByTitle(search)) {
      Books b = new Books();
      b.setId(doc.getInteger("bookID"));
      b.setTitle(doc.getString("title"));
      b.setAuthors(doc.getString("authors"));
      b.setAverageRating(doc.getDouble("average_rating"));
      b.setLanguage(doc.getString("language_code"));
      b.setNumPages(doc.getInteger("num_pages"));
      b.setRatingsCount(doc.getInteger("ratings_count"));
      b.setReviewCount(doc.getInteger("text_reviews_count"));
      b.setPublicationDate(doc.getString("publication_date"));
      b.setPublisher(doc.getString("publisher"));
      listOfBooks.add(b);
    }

    return listOfBooks;

  }

  public List<Books> showBookDetails(String id){
    List<Books> listOfBooks = new LinkedList<>();
    for (Document doc : repo.showBookByTitle(id)) {
      Books b = new Books();
      b.setId(doc.getInteger("bookID"));
      b.setTitle(doc.getString("title"));
      b.setAuthors(doc.getString("authors"));
      b.setAverageRating(doc.getDouble("average_rating"));
      b.setLanguage(doc.getString("language_code"));
      b.setNumPages(doc.getInteger("num_pages"));
      b.setRatingsCount(doc.getInteger("ratings_count"));
      b.setReviewCount(doc.getInteger("text_reviews_count"));
      b.setPublicationDate(doc.getString("publication_date"));
      b.setPublisher(doc.getString("publisher"));
      listOfBooks.add(b);
      System.out.println("titlerrrrr" + b.getTitle());
    }
    return listOfBooks;

  }
}
