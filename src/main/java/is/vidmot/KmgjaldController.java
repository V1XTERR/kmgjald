package is.vidmot;

import is.vinnsla.Kmgjald;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class KmgjaldController {

    @FXML private TextField flokkurField;
    @FXML private TextField upphafField;
    @FXML private TextField lokField;

    @FXML private TextField gjaldAkilometraField;
    @FXML private TextField manKmField;
    @FXML private TextField manGjaldField;

    @FXML private TextField heildKmField;
    @FXML private TextField heildGjaldField;
    @FXML private TextField fjoldiManadaField;

    @FXML private Label villaLabel;

    private final Kmgjald vinnsla = new Kmgjald();

    @FXML
    private void initialize() {
        uppfaeraHeild();
        hreinsaInntakLit();
    }

    @FXML
    private void skraKmStodu(ActionEvent e) {
        hreinsaInntakLit();
        villaLabel.setText("");

        String flokkur = flokkurField.getText() == null ? "" : flokkurField.getText().trim().toUpperCase();

        Integer upphaf = parsePosInt(upphafField, "Upphaf þarf að vera jákvæð tala");
        Integer lok = parsePosInt(lokField, "Lok þarf að vera jákvæð tala");

        if (!vinnsla.erLoglegt(flokkur)) {
            markRangt(flokkurField);
            setVilla("Flokkur þarf að vera A eða C");
            return;
        }

        if (upphaf == null || lok == null) return;

        if (lok < upphaf) {
            markRangt(lokField);
            setVilla("Lokastaða má ekki vera minni en upphafsstaða");
            return;
        }

        int km = lok - upphaf;
        int gjald = vinnsla.reiknaManGjald(km, flokkur);

        gjaldAkilometraField.setText(String.valueOf(vinnsla.getGjaldKilometra(flokkur)));
        manKmField.setText(String.valueOf(km));
        manGjaldField.setText(String.valueOf(gjald));
    }

    @FXML
    private void hreinsa(ActionEvent e) {
        flokkurField.clear();
        upphafField.clear();
        lokField.clear();
        gjaldAkilometraField.clear();
        manKmField.setText("0");
        manGjaldField.setText("0");
        villaLabel.setText("");
        hreinsaInntakLit();
    }

    private void uppfaeraHeild() {
        heildKmField.setText(String.valueOf(vinnsla.getHeildEknirKm()));
        heildGjaldField.setText(String.valueOf(vinnsla.getHeildarGreidsla()));
        fjoldiManadaField.setText(String.valueOf(vinnsla.getFjoldiManada()));
    }

    private Integer parsePosInt(TextField f, String msg) {
        try {
            int v = Integer.parseInt(f.getText().trim());
            if (v < 0) {
                markRangt(f);
                setVilla(msg);
                return null;
            }
            return v;
        } catch (Exception ex) {
            markRangt(f);
            setVilla(msg);
            return null;
        }
    }

    private void setVilla(String s) {
        villaLabel.setText(s);
    }

    private void markRangt(TextField f) {
        f.getStyleClass().add("rangt-inntak");
    }

    private void hreinsaInntakLit() {
        flokkurField.getStyleClass().remove("rangt-inntak");
        upphafField.getStyleClass().remove("rangt-inntak");
        lokField.getStyleClass().remove("rangt-inntak");
    }
}
