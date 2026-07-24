package com.vashanam.ui;

import com.vashanam.model.Song;
import com.vashanam.repository.SongRepository;
import com.vashanam.service.MusicPlayerService;
import com.vashanam.service.SongImportService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.stage.DirectoryChooser;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.ChoiceDialog;
import java.util.List;
import java.util.Optional;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseButton;

import com.vashanam.model.FavoriteSlot;
import com.vashanam.repository.FavoriteRepository;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.ByteArrayInputStream;
import com.vashanam.service.QueueService;
import javafx.scene.media.MediaPlayer;
import com.vashanam.service.VoiceRecognitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.vashanam.service.VoiceService;





@Component
public class MainController implements Initializable {


    @FXML
    private TableView<Song> songTable;

    @FXML
    private TextField searchField;

    @FXML
    private Button voiceButton;

    @FXML
    private GridPane quickAccessPane;

    @FXML
    private TableColumn<Song, String> titleColumn;

    @FXML
    private TableColumn<Song, String> artistColumn;

    @FXML
    private TableColumn<Song, String> albumColumn;

    @FXML
    private TableColumn<Song, String> genreColumn;

    private ObservableList<Song> allSongs;
    @FXML
    private Label nowPlayingTitle;

    @FXML
    private Label nowPlayingArtist;

    @FXML
    private Label nowPlayingAlbum;

    @FXML
    private ImageView albumCover;
    @FXML
    private Slider progressSlider;

    @FXML
    private Label currentTime;

    @FXML
    private Label totalTime;

    @FXML
    private Button playPauseButton;


    @Autowired
    private VoiceService voiceService;




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        titleColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTitle()));

        artistColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getArtist()));

        albumColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getAlbum()));

        genreColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGenre()));

        createQuickAccessButtons();
        loadSongs();
        playPauseButton.setStyle("""
    -fx-font-size:22px;
    -fx-font-weight:bold;
    -fx-background-radius:50;
""");



        // Live Search
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {

            System.out.println("Searching: " + newValue);

            SongRepository repository = new SongRepository();

            if (newValue == null || newValue.isBlank()) {

                ObservableList<Song> songs =
                        FXCollections.observableArrayList(repository.findAll());

                System.out.println("Loaded: " + songs.size());

                songTable.setItems(songs);

            } else {

                ObservableList<Song> result =
                        FXCollections.observableArrayList(repository.search(newValue));

                System.out.println("Results: " + result.size());

                songTable.setItems(result);

            }

        });
        // Double Click Play
        songTable.setOnMouseClicked(event -> {

            if (event.getButton() == MouseButton.PRIMARY
                    && event.getClickCount() == 2) {

                Song song = songTable.getSelectionModel().getSelectedItem();

                if (song != null) {

                    QueueService.addSong(song);

                    MusicPlayerService.play(song.getFilePath());

                }

            }

        });

    }

    private void createQuickAccessButtons() {

        int slot = 1;

        for (int row = 0; row < 6; row++) {

            for (int col = 0; col < 5; col++) {

                Button button = new Button("+ Add Song");

                button.setPrefSize(150, 60);

                String[] colors = {
                        "#2196F3", // Blue
                        "#9C27B0", // Purple
                        "#F44336", // Red
                        "#4CAF50", // Green
                        "#FF9800"  // Orange
                };

                String color = colors[(slot - 1) % colors.length];

                button.setStyle(
                        "-fx-background-color:" + color + ";" +
                                "-fx-text-fill:white;" +
                                "-fx-font-size:14;" +
                                "-fx-font-weight:bold;" +
                                "-fx-background-radius:12;" +
                                "-fx-cursor:hand;" +
                                "-fx-effect:dropshadow(gaussian, " + color + ", 15, 0.6, 0, 0);"
                );

                button.setOnMouseEntered(e -> {
                    button.setScaleX(1.08);
                    button.setScaleY(1.08);
                });

                button.setOnMouseExited(e -> {
                    button.setScaleX(1.0);
                    button.setScaleY(1.0);
                });

                int currentSlot = slot;
                // Load saved song
                FavoriteRepository favoriteRepository = new FavoriteRepository();
                FavoriteSlot favorite = favoriteRepository.findBySlot(currentSlot);

                if (favorite != null) {

                    SongRepository songRepository = new SongRepository();
                    Song song = songRepository.findById(favorite.getSongId());

                    if (song != null) {
                        button.setText(song.getTitle());
                    }
                }

                // LEFT CLICK
                button.setOnAction(e -> {

                    FavoriteRepository repo = new FavoriteRepository();

                    FavoriteSlot slotData = repo.findBySlot(currentSlot);

                    if (slotData == null) {
                        assignSongToSlot(currentSlot, button);
                        return;
                    }

                    SongRepository songRepo = new SongRepository();
                    Song song = songRepo.findById(slotData.getSongId());

                    if (song != null) {

                        QueueService.addSong(song);

                        nowPlayingTitle.setText("Title : " + song.getTitle());
                        nowPlayingArtist.setText("Artist : " + song.getArtist());
                        nowPlayingAlbum.setText("Album : " + song.getAlbum());

                        if (song.getAlbumArt() != null) {
                            albumCover.setImage(new Image(new ByteArrayInputStream(song.getAlbumArt())));
                        } else {
                            albumCover.setImage(null);
                        }

                        MusicPlayerService.play(song.getFilePath());
                        updateProgress();
                    }

                });

                // RIGHT CLICK MENU
                ContextMenu menu = new ContextMenu();

                MenuItem changeSong = new MenuItem("✏ Change Song");
                MenuItem removeSong = new MenuItem("🗑 Remove Song");

                menu.getItems().addAll(changeSong, removeSong);

                changeSong.setOnAction(e ->
                        assignSongToSlot(currentSlot, button));

                removeSong.setOnAction(e -> {

                    FavoriteRepository repo = new FavoriteRepository();
                    repo.delete(currentSlot);

                    button.setText("+ Add Song");

                });

                button.setOnMousePressed(event -> {

                    if (event.getButton() == MouseButton.SECONDARY) {
                        menu.show(button, event.getScreenX(), event.getScreenY());
                    }

                });

                quickAccessPane.add(button, col, row);

                slot++;

            }

        }

    }

    @FXML
    public void importSongs() {

        DirectoryChooser chooser = new DirectoryChooser();

        chooser.setTitle("Select Music Folder");

        File folder = chooser.showDialog(null);

        if (folder == null)
            return;

        SongImportService importer = new SongImportService();

        importer.importFolder(folder.getAbsolutePath());

        loadSongs();

    }

    private void loadSongs() {

        SongRepository repository = new SongRepository();

        allSongs = FXCollections.observableArrayList(repository.findAll());

        songTable.setItems(allSongs);

    }

    @FXML
    private void playSong() {

        Song song = songTable.getSelectionModel().getSelectedItem();

        if (song == null)
            return;

        QueueService.addSong(song);

        nowPlayingTitle.setText("Title : " + song.getTitle());
        nowPlayingArtist.setText("Artist : " + song.getArtist());
        nowPlayingAlbum.setText("Album : " + song.getAlbum());

        if (song.getAlbumArt() != null) {
            albumCover.setImage(new Image(new ByteArrayInputStream(song.getAlbumArt())));
        } else {
            albumCover.setImage(null);
        }

        MusicPlayerService.play(song.getFilePath());

        playPauseButton.setText("⏸");

        updateProgress();

    }



    @FXML
    private void stopSong() {

        MusicPlayerService.stop();

    }

    @FXML
    private void previousSong() {

        System.out.println("Previous");

    }

    @FXML
    private void nextSong() {

        System.out.println("Next");

    }
    private void assignSongToSlot(int slotNumber, Button button) {

        SongRepository songRepository = new SongRepository();

        List<Song> songs = songRepository.findAll();

        if (songs.isEmpty()) {
            return;
        }

        ChoiceDialog<Song> dialog =
                new ChoiceDialog<>(songs.get(0), songs);

        dialog.setTitle("Assign Song");
        dialog.setHeaderText("Choose a song");
        dialog.setContentText("Song:");

        Optional<Song> result = dialog.showAndWait();

        if (result.isPresent()) {

            Song selected = result.get();

            button.setText(selected.getTitle());

            FavoriteSlot slot = new FavoriteSlot();
            slot.setSlotNumber(slotNumber);
            slot.setSongId(selected.getId());

            FavoriteRepository repository = new FavoriteRepository();
            repository.save(slot);
        }
    }
    private void updateProgress() {

        MediaPlayer player = MusicPlayerService.getPlayer();

        if (player == null)
            return;

        player.currentTimeProperty().addListener((obs, oldTime, newTime) -> {

            progressSlider.setValue(newTime.toSeconds());

            currentTime.setText(formatTime(newTime.toSeconds()));

        });

        player.setOnReady(() -> {

            double total = player.getTotalDuration().toSeconds();

            progressSlider.setMax(total);

            totalTime.setText(formatTime(total));

        });

    }
    private String formatTime(double seconds) {

        int min = (int) seconds / 60;
        int sec = (int) seconds % 60;

        return String.format("%02d:%02d", min, sec);

    }
    private void initializeProgress(MediaPlayer player) {

        player.setOnReady(() -> {

            double total = player.getTotalDuration().toSeconds();

            progressSlider.setMin(0);
            progressSlider.setMax(total);

            totalTime.setText(formatTime(total));

            System.out.println("UI Duration : " + total);


            player.currentTimeProperty().addListener((obs, oldValue, newValue) -> {

                double current = newValue.toSeconds();

                progressSlider.setValue(current);

                currentTime.setText(formatTime(current));

            });


            progressSlider.setOnMouseReleased(e -> {

                player.seek(
                        javafx.util.Duration.seconds(
                                progressSlider.getValue()
                        )
                );

            });

        });

    }
    @FXML
    private void togglePlayPause() {

        MediaPlayer player = MusicPlayerService.getPlayer();

        if (player == null)
            return;

        if (player.getStatus() == MediaPlayer.Status.PLAYING) {

            MusicPlayerService.pause();
            playPauseButton.setText("▶");

        } else {

            MusicPlayerService.resume();
            playPauseButton.setText("⏸");

        }

    }

    @FXML
    private void startVoice() {

        System.out.println("Voice button clicked");

        if (voiceService != null) {

            voiceService.startListening();

        } else {

            System.out.println("VoiceService is NULL");

        }

    }
}