package main;

import db.DbManager;

public class Main {

    public static void main(String[] args) {

        DbManager.initialize();

        launch(args);
    }
}
