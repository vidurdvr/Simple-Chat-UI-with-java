package chatui;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ChatWindow {
    public interface MessageListener {
        void onMessageSent(String message);
    }
    
    private JFrame frame;
    private JPanel chatPanel;
    private Box verticalBox;
    private JTextField inputField;
    private MessageListener messageListener;
    private JScrollPane scrollPane;
    
    private Point initialClick;
    
    public ChatWindow(String title, String userName, int windowX, MessageListener listener) {
        this.messageListener = listener;
        
        frame = new JFrame();
        frame.setSize(450, 700);
        frame.setLocation(windowX, 50);
        frame.setUndecorated(true);
        frame.getContentPane().setBackground(ChatTheme.BG_DARK);
        frame.setLayout(new BorderLayout());
        
        // Header
        JPanel header = createHeader(userName);
        frame.add(header, BorderLayout.NORTH);
        
        // Chat Area
        chatPanel = new JPanel();
        chatPanel.setBackground(ChatTheme.BG_DARK);
        chatPanel.setLayout(new BorderLayout());
        
        verticalBox = Box.createVerticalBox();
        chatPanel.add(verticalBox, BorderLayout.PAGE_START);
        
        scrollPane = new JScrollPane(chatPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        
        frame.add(scrollPane, BorderLayout.CENTER);
        
        // Input Area
        JPanel inputPanel = createInputPanel();
        frame.add(inputPanel, BorderLayout.SOUTH);
        
        frame.setVisible(true);
    }
    
    private JPanel createHeader(String userName) {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, ChatTheme.HEADER_BG, getWidth(), 0, ChatTheme.BG_DARK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        header.setLayout(new BorderLayout());
        header.setPreferredSize(new Dimension(450, 70));
        header.setOpaque(false);
        
        // Drag window support
        header.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint();
                frame.getComponentAt(initialClick);
            }
        });
        
        header.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int thisX = frame.getLocation().x;
                int thisY = frame.getLocation().y;
                int xMoved = e.getX() - initialClick.x;
                int yMoved = e.getY() - initialClick.y;
                int X = thisX + xMoved;
                int Y = thisY + yMoved;
                frame.setLocation(X, Y);
            }
        });
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        leftPanel.setOpaque(false);
        
        // Back Button
        JLabel backLabel = new JLabel("❮");
        backLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        backLabel.setForeground(Color.WHITE);
        backLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent ae) {
                System.exit(0);
            }
        });
        leftPanel.add(backLabel);
        
        // Avatar
        JPanel avatar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ChatTheme.ACCENT_TEAL);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 20));
                FontMetrics fm = g2.getFontMetrics();
                String initial = userName.substring(0, 1).toUpperCase();
                int textWidth = fm.stringWidth(initial);
                int textHeight = fm.getAscent();
                g2.drawString(initial, (getWidth() - textWidth)/2, (getHeight() + textHeight)/2 - 3);
                g2.dispose();
            }
        };
        avatar.setPreferredSize(new Dimension(40, 40));
        avatar.setOpaque(false);
        leftPanel.add(avatar);
        
        // Name & Status
        JPanel namePanel = new JPanel();
        namePanel.setLayout(new BoxLayout(namePanel, BoxLayout.Y_AXIS));
        namePanel.setOpaque(false);
        
        JLabel nameLabel = new JLabel(userName);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(ChatTheme.getHeaderFont());
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        statusPanel.setOpaque(false);
        
        JPanel onlineDot = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ChatTheme.ONLINE_DOT);
                g2.fillOval(0, 4, 8, 8);
                g2.dispose();
            }
        };
        onlineDot.setPreferredSize(new Dimension(12, 16));
        onlineDot.setOpaque(false);
        
        JLabel statusLabel = new JLabel("Active");
        statusLabel.setForeground(ChatTheme.TEXT_MUTED);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        statusPanel.add(onlineDot);
        statusPanel.add(statusLabel);
        
        namePanel.add(Box.createVerticalStrut(5));
        namePanel.add(nameLabel);
        namePanel.add(statusPanel);
        
        leftPanel.add(namePanel);
        header.add(leftPanel, BorderLayout.WEST);
        
        // Right Icons Panel
        JPanel rightIcons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        rightIcons.setOpaque(false);
        
        JLabel videoIcon = new JLabel("🎥"); // Unicode fallback
        videoIcon.setForeground(Color.WHITE);
        videoIcon.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        
        JLabel phoneIcon = new JLabel("📞");
        phoneIcon.setForeground(Color.WHITE);
        phoneIcon.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        
        JLabel moreIcon = new JLabel("⋮");
        moreIcon.setForeground(Color.WHITE);
        moreIcon.setFont(new Font("Segoe UI", Font.BOLD, 22));
        
        rightIcons.add(videoIcon);
        rightIcons.add(phoneIcon);
        rightIcons.add(moreIcon);
        
        header.add(rightIcons, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createInputPanel() {
        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setBackground(ChatTheme.BG_DARK);
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        RoundedPanel textBg = new RoundedPanel(24);
        textBg.setBackground(ChatTheme.INPUT_BG);
        textBg.setLayout(new BorderLayout());
        textBg.setBorder(new EmptyBorder(5, 15, 5, 15));
        
        inputField = new JTextField();
        inputField.setOpaque(false);
        inputField.setBorder(null);
        inputField.setForeground(Color.WHITE);
        inputField.setCaretColor(Color.WHITE);
        inputField.setFont(ChatTheme.getBodyFont());
        
        inputField.addActionListener(e -> sendMessage());
        
        textBg.add(inputField, BorderLayout.CENTER);
        
        inputPanel.add(textBg, BorderLayout.CENTER);
        
        // Send Button
        JPanel sendButton = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ChatTheme.ACCENT_TEAL);
                g2.fillOval(0, 0, getWidth(), getHeight());
                
                // Draw arrow
                g2.setColor(Color.WHITE);
                int[] xPoints = {15, 25, 15};
                int[] yPoints = {15, 20, 25};
                g2.fillPolygon(xPoints, yPoints, 3);
                
                g2.dispose();
            }
        };
        sendButton.setPreferredSize(new Dimension(45, 45));
        sendButton.setOpaque(false);
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sendButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                sendMessage();
            }
        });
        
        inputPanel.add(sendButton, BorderLayout.EAST);
        
        return inputPanel;
    }
    
    private void sendMessage() {
        String msg = inputField.getText().trim();
        if (!msg.isEmpty()) {
            inputField.setText("");
            addMessage(msg, true);
            if (messageListener != null) {
                messageListener.onMessageSent(msg);
            }
        }
    }
    
    public void addMessage(String text, boolean isSent) {
        JPanel bubblePanel = new RoundedPanel(18);
        bubblePanel.setBackground(isSent ? ChatTheme.SENT_BUBBLE : ChatTheme.RECVD_BUBBLE);
        bubblePanel.setLayout(new BoxLayout(bubblePanel, BoxLayout.Y_AXIS));
        bubblePanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        
        JLabel textLabel = new JLabel("<html><p style=\"width: 200px\">" + text + "</p></html>");
        textLabel.setFont(ChatTheme.getBodyFont());
        textLabel.setForeground(Color.WHITE);
        
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        JLabel timeLabel = new JLabel(sdf.format(cal.getTime()));
        timeLabel.setFont(ChatTheme.getTimeFont());
        timeLabel.setForeground(ChatTheme.TEXT_MUTED);
        
        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        timePanel.setOpaque(false);
        timePanel.add(timeLabel);
        
        bubblePanel.add(textLabel);
        bubblePanel.add(timePanel);
        
        JPanel wrapper = new JPanel(new FlowLayout(isSent ? FlowLayout.RIGHT : FlowLayout.LEFT));
        wrapper.setOpaque(false);
        wrapper.add(bubblePanel);
        
        verticalBox.add(wrapper);
        verticalBox.add(Box.createVerticalStrut(10));
        
        frame.validate();
        
        // Auto scroll to bottom
        JScrollBar vertical = scrollPane.getVerticalScrollBar();
        SwingUtilities.invokeLater(() -> vertical.setValue(vertical.getMaximum()));
    }
    
    public JFrame getFrame() {
        return frame;
    }
}
