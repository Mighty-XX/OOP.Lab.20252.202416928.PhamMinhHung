package hust.soict.elitech.aims.screen.manager;

import javax.swing.*;
import java.awt.*;
import hust.soict.elitech.aims.media.*;
import java.awt.event.*;


public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
    JButton playButton = new JButton("Play");
    playButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Hiển thị JDialog thông báo đang phát Media
            JDialog dialog = new JDialog();
            dialog.setTitle("Playing Media");
            dialog.setSize(300, 200);
            dialog.add(new JLabel("Now playing: " + media.getTitle(), JLabel.CENTER));
            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);
        }
    });
    container.add(playButton);
}

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
}