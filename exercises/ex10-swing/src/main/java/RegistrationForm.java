import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Right now every component is
 * crammed into a single row. Rearrange the components in {@link #buildForm()} —
 * using nested panels and layout managers (see 4.2) — so the window matches the
 * target screenshot in the notes: the two labelled text fields stacked
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel. Change the layout here — the components you need are
   * all present, but they are arranged in a single row rather than stacked.
   *
   * @return the form's root panel
   */
  public static javax.swing.JPanel buildForm() {
      javax.swing.JPanel panel = new javax.swing.JPanel();
      panel.setLayout(new javax.swing.BoxLayout(
              panel, javax.swing.BoxLayout.Y_AXIS));

      javax.swing.JPanel firstNamePanel =
              new javax.swing.JPanel(new java.awt.FlowLayout(
                      java.awt.FlowLayout.LEFT));
      firstNamePanel.add(new javax.swing.JLabel("First name:"));
      firstNamePanel.add(new javax.swing.JTextField(12));

      javax.swing.JPanel lastNamePanel =
              new javax.swing.JPanel(new java.awt.FlowLayout(
                      java.awt.FlowLayout.LEFT));
      lastNamePanel.add(new javax.swing.JLabel("Last name:"));
      lastNamePanel.add(new javax.swing.JTextField(12));

      javax.swing.JPanel buttonsPanel =
              new javax.swing.JPanel(new java.awt.FlowLayout(
                      java.awt.FlowLayout.CENTER));
      buttonsPanel.add(new javax.swing.JButton("Submit"));
      buttonsPanel.add(new javax.swing.JButton("Cancel"));

      panel.add(firstNamePanel);
      panel.add(lastNamePanel);
      panel.add(buttonsPanel);

      return panel;
  }

    /** Shows the form in a window so you can compare it with the target picture. */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            javax.swing.JFrame frame =
                    new javax.swing.JFrame("Registration");
            frame.setDefaultCloseOperation(
                    javax.swing.JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(buildForm());
            frame.pack();
            frame.setVisible(true);
        });
    }
}
