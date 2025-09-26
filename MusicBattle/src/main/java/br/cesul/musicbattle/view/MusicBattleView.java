package br.cesul.musicbattle.view;


import br.cesul.musicbattle.model.Track;
import br.cesul.musicbattle.viewmodel.MusicBattleViewModel;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.cell.PropertyValueFactory;

public class MusicBattleView {
    @FXML private TextField filterField;
    @FXML private ComboBox rankingCombo;
    @FXML private Button voteBtn;
    @FXML private TextField musicField;
    @FXML private TextField artistField;
    @FXML private TableView<Track> table;
    @FXML private TableColumn<Track, String> colTitle;
    @FXML private TableColumn<Track, String> colArtist;
    @FXML private TableColumn<Track, String> colVote;

    private final MusicBattleViewModel vm = new MusicBattleViewModel();

    @FXML
    private void initializa(){

        musicField.textProperty().bindBidirectional(vm.titlePropery());
        artistField.textProperty().bindBidirectional(vm.artistProperty());
        colTitle.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colArtist.setCellValueFactory(new PropertyValueFactory<>("artista"));
        colVote.setCellValueFactory(new PropertyValueFactory<>("votos"));
        rankingCombo.setItems(FXCollections.observableArrayList("Por votos", "Por Título", "Por artista"));
        voteBtn.setOnAction(e -> {
            vm.addTrack();
        });
        table.setItems(vm.getItens());
        filterField.textProperty().bindBidirectional(vm.filterText());



    }
}
