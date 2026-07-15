package com.api.Comics.entities;

import com.api.Comics.constants.Grade;
import lombok.Data;

import javax.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@Table(name = "Comics")
public class ComicEntity {

    @Id
    @Column(name = "ComicID")
    private int comicID;

    @Column(name = "Title")
    private String title;

    @Column(name = "Volume")
    private int volume;

    @Column(name = "Issue")
    private double issue;

    @Column(name = "publicationDate")
    private LocalDate publicationDate;

    @Column(name = "StoryTitle")
    private String storyTitle;

    @Column(name = "Publisher")
    private String publisher;

    @Column(name = "PricePaid")
    private double pricePaid;

    @Column(name = "Value")
    private double value;

    @Column(name = "Grade")
    private Grade grade;

    @Column(name = "Picture")
    private String picture;

    //The values for RecordCreationDate and LastUpdated are handled on the DB side.
    @Column(name = "RecordCreationDate", insertable = false, updatable = false)
    private Timestamp recordCreationDate;

    @Column(name = "LastUpdated", insertable = false, updatable = false)
    private Timestamp lastUpdated;

    @OneToMany(targetEntity = NoteEntity.class, cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "ComicID", referencedColumnName = "ComicID")
    @OrderBy("Notes ASC")
    private List<NoteEntity> notes;
}
