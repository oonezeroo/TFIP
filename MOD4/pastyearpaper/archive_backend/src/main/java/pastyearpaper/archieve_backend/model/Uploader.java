package pastyearpaper.archieve_backend.model;

import java.util.List;

public class Uploader {

    String _id;
    String name;
    String title;
    String comments;
    List<String> archive;
    public Uploader() {
    }
    public Uploader(String _id, String name, String title, String comments, List<String> archive) {
        this._id = _id;
        this.name = name;
        this.title = title;
        this.comments = comments;
        this.archive = archive;
    }
    public String get_id() {
        return _id;
    }
    public void set_id(String _id) {
        this._id = _id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }
    public List<String> getArchive() {
        return archive;
    }
    public void setArchive(List<String> archive) {
        this.archive = archive;
    }
    

    
    
    
}
