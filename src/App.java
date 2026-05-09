import javax.swing.SwingUtilities;
import view.PenjualanFrame;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PenjualanFrame frame = new PenjualanFrame();
            frame.setVisible(true);
        });
    }
}
