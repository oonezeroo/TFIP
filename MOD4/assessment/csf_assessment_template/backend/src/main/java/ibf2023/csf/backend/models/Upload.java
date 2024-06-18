package ibf2023.csf.backend.models;

import java.time.LocalDateTime;
import java.util.Date;

import com.mongodb.lang.NonNull;
import com.mongodb.lang.Nullable;

public class Upload {
    private String _id;
    private String title;
    private String comments;
    private String url;
    private Long size;
    private String date;
    
    public Upload(String _id, String title, @Nullable String comments, String url, Long size, String date) {
        this._id = _id;
        this.title = title;
        this.comments = comments;
        this.url = url;
        this.size = size;
        this.date = date;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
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

    public void setComments(@Nullable String comments) {
        this.comments = comments;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
   

    
    
    


}