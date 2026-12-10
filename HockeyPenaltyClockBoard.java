import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HockeyPenaltyClockBoard extends JFrame {

    // ── Penalty state ────────────────────────────────────────────────────────
    private int homeSeconds = 120;
    private int awaySeconds = 120;
    private boolean homeRunning = false;
    private boolean awayRunning = false;

    // ── UI components ─────────────────────────────────────────────────────────
    private final JLabel homeTimerLabel = new JLabel("2:00", SwingConstants.CENTER);
    private final JLabel awayTimerLabel = new JLabel("2:00", SwingConstants.CENTER);

    private final JButton homeStartBtn  = new JButton("▶ Start");
    private final JButton homeResetBtn  = new JButton("⟳ Reset");
    private final JButton home2MinBtn   = new JButton("2 Min");
    private final JButton home5MinBtn   = new JButton("5 Min");

    private final JButton awayStartBtn  = new JButton("▶ Start");
    private final JButton awayResetBtn  = new JButton("⟳ Reset");
    private final JButton away2MinBtn   = new JButton("2 Min");
    private final JButton away5MinBtn   = new JButton("5 Min");

    // ── Timers ────────────────────────────────────────────────────────────────
    private final javax.swing.Timer homeTimer = new javax.swing.Timer(1000, e -> tickHome());
    private final javax.swing.Timer awayTimer = new javax.swing.Timer(1000, e -> tickAway());

    // ── Constructor ───────────────────────────────────────────────────────────
    public HockeyPenaltyClockBoard() {
        setTitle("🏒 Hockey Penalty Clock Board");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(15, 20, 40));

        // Header
        JLabel header = new JLabel("HOCKEY PENALTY CLOCK", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 26));
        header.setForeground(new Color(255, 210, 0));
        header.setBorder(BorderFactory.createEmptyBorder(16, 0, 8, 0));
        add(header, BorderLayout.NORTH);

        // Center: two penalty panels side by side
        JPanel center = new JPanel(new GridLayout(1, 2, 20, 0));
        center.setBackground(new Color(15, 20, 40));
        center.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        center.add(buildTeamPanel("🏠 HOME", homeTimerLabel,
                homeStartBtn, homeResetBtn, home2MinBtn, home5MinBtn, new Color(30, 80, 160)));
        center.add(buildTeamPanel("✈ AWAY", awayTimerLabel,
                awayStartBtn, awayResetBtn, away2MinBtn, away5MinBtn, new Color(160, 30, 30)));
        add(center, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Select duration, then press Start", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.ITALIC, 12));
        footer.setForeground(new Color(160, 170, 190));
        footer.setBorder(BorderFactory.createEmptyBorder(6, 0, 14, 0));
        add(footer, BorderLayout.SOUTH);

        // ── Button actions ────────────────────────────────────────────────────
        home2MinBtn.addActionListener(e -> { homeSeconds = 120; updateLabel(homeTimerLabel, homeSeconds); });
        home5MinBtn.addActionListener(e -> { homeSeconds = 300; updateLabel(homeTimerLabel, homeSeconds); });
        homeStartBtn.addActionListener(e -> toggleHome());
        homeResetBtn.addActionListener(e -> resetHome());

        away2MinBtn.addActionListener(e -> { awaySeconds = 120; updateLabel(awayTimerLabel, awaySeconds); });
        away5MinBtn.addActionListener(e -> { awaySeconds = 300; updateLabel(awayTimerLabel, awaySeconds); });
        awayStartBtn.addActionListener(e -> toggleAway());
        awayResetBtn.addActionListener(e -> resetAway());

        pack();
        setMinimumSize(new Dimension(560, 340));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ── Build a team penalty panel ────────────────────────────────────────────
    private JPanel buildTeamPanel(String title, JLabel timerLabel,
                                   JButton startBtn, JButton resetBtn,
                                   JButton btn2, JButton btn5,
                                   Color accentColor) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(22, 28, 55));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 2, true),
                BorderFactory.createEmptyBorder(14, 18, 14, 18)));

        // Team title
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(accentColor);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Timer display
        timerLabel.setFont(new Font("Courier New", Font.BOLD, 64));
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Duration buttons row
        JPanel durationRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        durationRow.setBackground(new Color(22, 28, 55));
        styleSmallBtn(btn2, accentColor);
        styleSmallBtn(btn5, accentColor);
        durationRow.add(btn2);
        durationRow.add(btn5);

        // Control buttons row
        JPanel controlRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        controlRow.setBackground(new Color(22, 28, 55));
        stylePrimaryBtn(startBtn, new Color(40, 160, 80));
        stylePrimaryBtn(resetBtn, new Color(90, 90, 110));
        controlRow.add(startBtn);
        controlRow.add(resetBtn);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(timerLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(durationRow);
        panel.add(Box.createVerticalStrut(8));
        panel.add(controlRow);

        return panel;
    }

    // ── Timer tick handlers ───────────────────────────────────────────────────
    private void tickHome() {
        if (homeSeconds > 0) {
            homeSeconds--;
            updateLabel(homeTimerLabel, homeSeconds);
        }
        if (homeSeconds == 0) {
            homeTimer.stop();
            homeRunning = false;
            homeStartBtn.setText("▶ Start");
            homeTimerLabel.setForeground(new Color(255, 80, 80));
        }
    }

    private void tickAway() {
        if (awaySeconds > 0) {
            awaySeconds--;
            updateLabel(awayTimerLabel, awaySeconds);
        }
        if (awaySeconds == 0) {
            awayTimer.stop();
            awayRunning = false;
            awayStartBtn.setText("▶ Start");
            awayTimerLabel.setForeground(new Color(255, 80, 80));
        }
    }

    // ── Toggle / Reset helpers ────────────────────────────────────────────────
    private void toggleHome() {
        if (!homeRunning) {
            homeTimer.start();
            homeRunning = true;
            homeStartBtn.setText("⏸ Pause");
            homeTimerLabel.setForeground(Color.WHITE);
        } else {
            homeTimer.stop();
            homeRunning = false;
            homeStartBtn.setText("▶ Start");
        }
    }

    private void resetHome() {
        homeTimer.stop();
        homeRunning = false;
        homeSeconds = 120;
        homeStartBtn.setText("▶ Start");
        homeTimerLabel.setForeground(Color.WHITE);
        updateLabel(homeTimerLabel, homeSeconds);
    }

    private void toggleAway() {
        if (!awayRunning) {
            awayTimer.start();
            awayRunning = true;
            awayStartBtn.setText("⏸ Pause");
            awayTimerLabel.setForeground(Color.WHITE);
        } else {
            awayTimer.stop();
            awayRunning = false;
            awayStartBtn.setText("▶ Start");
        }
    }

    private void resetAway() {
        awayTimer.stop();
        awayRunning = false;
        awaySeconds = 120;
        awayStartBtn.setText("▶ Start");
        awayTimerLabel.setForeground(Color.WHITE);
        updateLabel(awayTimerLabel, awaySeconds);
    }

    // ── Label update ──────────────────────────────────────────────────────────
    private void updateLabel(JLabel label, int totalSeconds) {
        int m = totalSeconds / 60;
        int s = totalSeconds % 60;
        label.setText(String.format("%d:%02d", m, s));
    }

    // ── Button styling helpers ────────────────────────────────────────────────
    private void stylePrimaryBtn(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
    }

    private void styleSmallBtn(JButton btn, Color accent) {
        btn.setBackground(new Color(35, 42, 75));
        btn.setForeground(accent);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accent, 1, true),
                BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
    }

    // ── Entry point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HockeyPenaltyClockBoard::new);
    }
}
