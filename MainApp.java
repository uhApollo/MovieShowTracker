package com.media;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.print.attribute.standard.Media;

public class MainApp extends Application{

    @Override
    public void start(Stage stage) {

        TableView<MediaItem> table = new TableView<>();

        TableColumn<MediaItem, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<MediaItem, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));

        table.getColumns().addAll(titleCol, typeCol);

        table.setItems(FXCollections.observableArrayList(MediaDAO.getAllMedia()));

        TextField titlefield = new TextField();
        titlefield.setPromptText("Title");

        TextField typefield = new TextField();
        typefield.setPromptText("Type");

        Button addButon = new Button ("Add");

        addButon.setOnAction(e -> {
            String title = titlefield.getText();
            String type = typefield.getText();

            if (!title.isEmpty() && !type.isEmpty()){
                MediaDAO.addMedia(title, type);

                table.setItems(FXCollections.observableArrayList(MediaDAO.getAllMedia()));

                titlefield.clear();
                typefield.clear();
            }
        });

        Button deleteButton = new Button("Delete");

        deleteButton.setOnAction(e -> {
            MediaItem selected = table.getSelectionModel().getSelectedItem();

            if (selected != null){
                MediaDAO.deleteMedia(selected.getId());

                table.setItems(FXCollections.observableArrayList(MediaDAO.getAllMedia()));

            }
        });

        Button updateButton = new Button("Update");

        updateButton.setOnAction(e -> {
            MediaItem selected = table.getSelectionModel().getSelectedItem();

            if (selected != null){
                String title = titlefield.getText();
                String type = typefield.getText();

                if (!title.isEmpty() && !type.isEmpty()) {
                    MediaDAO.updateMedia(selected.getId(), title , type);

                    table.setItems(FXCollections.observableArrayList(MediaDAO.getAllMedia()));

                    titlefield.clear();
                    typefield.clear();
                }
            }
        });

        VBox root = new VBox(10, table, titlefield, typefield, addButon, deleteButton, updateButton);
        Scene scene = new Scene(root, 600, 500);

        stage.setTitle("Movie Tracker");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args){
        launch();
    }
}