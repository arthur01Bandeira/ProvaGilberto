package br.cesul.musicbattle.viewmodel;

import br.cesul.musicbattle.model.Track;
import br.cesul.musicbattle.repository.TrackRepository;
import javafx.application.Platform;
import javafx.beans.InvalidationListener;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;

import java.util.Comparator;


public class MusicBattleViewModel {
    private final SimpleStringProperty title = new SimpleStringProperty();
    private final SimpleStringProperty artist = new SimpleStringProperty();
    private final SimpleStringProperty filterText = new SimpleStringProperty();
    private final ObservableList<Track> itens = FXCollections.observableArrayList();
    private final ObservableList<Track> selected = FXCollections.observableArrayList();
    private final TrackRepository repo = new TrackRepository();
    private final SimpleDoubleProperty votes = new SimpleDoubleProperty();
    public ObservableList<Track> getItens(){return itens;}
    public ObservableList<Track> getSelected(){return itens;}
    public SimpleStringProperty filterText(){return filterText;}
    public SimpleStringProperty artistProperty(){return artist;}
    public SimpleStringProperty titlePropery(){return title;}



    public MusicBattleViewModel() {
        itens.addAll(repo.findAll());
        itens.addListener((ListChangeListener<? super Track>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    change.getAddedSubList().forEach(repo::insert);

                }
                if (change.wasRemoved()) {
                    change.getRemoved().forEach(repo :: update);

                }
            }
            filterText.addListener((InvalidationListener) Comparator.comparing(Track::getTitle, String.CASE_INSENSITIVE_ORDER).thenComparing(Track::getArtist, String.CASE_INSENSITIVE_ORDER));
        }

        );
    }


    public void addTrack(){
        if(artist.get() == null || artist.get().isBlank()) return;
        if(artist.get() == null || title.get().isBlank()) return;
        Track track = new Track(title.get(), artist.get(), votes.get());
        itens.add(0, track);
        clearInputs();
    }
    private void clearInputs(){
        Platform.runLater(()->
        {
            artist.set("");
            title.set("");
        });
    }
}
