package domain;

public class Album {

    private Long id;
    private String title;
    private String releaseYear;
    private int trackCount;

    private Long musicianId;
    private Musician musician;

    public Album() {
    }

    public Album(String title, String releaseYear, int trackCount, Long musicianId) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.trackCount = trackCount;
        this.musicianId = musicianId;
    }

    public Album(Long id, String title, String releaseYear, int trackCount, Long musicianId) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.trackCount = trackCount;
        this.musicianId = musicianId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(String releaseYear) {
        this.releaseYear = releaseYear;
    }

    public int getTrackCount() {
        return trackCount;
    }

    public void setTrackCount(int trackCount) {
        this.trackCount = trackCount;
    }

    public Long getMusicianId() {
        return musicianId;
    }

    public void setMusicianId(Long musicianId) {
        this.musicianId = musicianId;
    }

    public Musician getMusician() {
        return musician;
    }

    public void setMusician(Musician musician) {
        this.musician = musician;
    }

    @Override
    public String toString() {
        return "Album { id=" + id +
                ", title=" + title +
                ", year=" + releaseYear +
                ", tracks=" + trackCount + " }";
    }
}