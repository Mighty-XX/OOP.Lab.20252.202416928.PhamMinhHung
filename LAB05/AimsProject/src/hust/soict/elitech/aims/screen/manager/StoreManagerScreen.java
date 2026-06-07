package hust.soict.elitech.aims.screen.manager;

import javax.swing.*;
import java.awt.*;

import hust.soict.elitech.aims.exception.DuplicateItemException;
import hust.soict.elitech.aims.store.Store;
import hust.soict.elitech.aims.media.*;
import java.util.ArrayList;

public class StoreManagerScreen extends JFrame {
    private Store store;

    public StoreManagerScreen(Store store) {
        this.store = store;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.setBackground(Color.WHITE);

        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setTitle("Store");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.setBackground(Color.WHITE);
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    JMenuBar createMenuBar() {
    JMenu menu = new JMenu("Options");

    // 1. Xử lý "View store": Quay lại màn hình hiển thị kho hàng
    JMenuItem viewStore = new JMenuItem("View store");
    viewStore.addActionListener(e -> {
        new StoreManagerScreen(store); // Mở màn hình View Store
        dispose(); // Đóng màn hình hiện tại
    });
    menu.add(viewStore);

    JMenu smUpdateStore = new JMenu("Update Store");

    // 2. Xử lý "Add Book"
    JMenuItem addBook = new JMenuItem("Add Book");
    addBook.addActionListener(e -> {
        new AddBookToStoreScreen(store); // Mở màn hình thêm Book
        dispose(); 
    });
    smUpdateStore.add(addBook);

    // 3. Xử lý "Add CD"
    JMenuItem addCD = new JMenuItem("Add CD");
    addCD.addActionListener(e -> {
        new AddCompactDiscToStoreScreen(store); // Mở màn hình thêm CD
        dispose();
    });
    smUpdateStore.add(addCD);

    // 4. Xử lý "Add DVD"
    JMenuItem addDVD = new JMenuItem("Add DVD");
    addDVD.addActionListener(e -> {
        new AddDigitalVideoDiscToStoreScreen(store); // Mở màn hình thêm DVD
        dispose();
    });
    smUpdateStore.add(addDVD);

    menu.add(smUpdateStore);

    JMenuBar menuBar = new JMenuBar();
    menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
    menuBar.setBackground(Color.WHITE);
    menuBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
    menuBar.add(menu);
    return menuBar;
}

    JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
        header.setBackground(Color.WHITE);

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font("Segoe UI", Font.BOLD, 50));
        title.setForeground(new Color(0, 102, 204));

        header.add(Box.createRigidArea(new Dimension(20, 20)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(Box.createRigidArea(new Dimension(20, 20)));

        return header;
    }

    JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(3, 3, 15, 15));
        center.setBackground(new Color(245, 245, 250));
        center.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        ArrayList<Media> mediaInStore = store.getItemsInStore();
        for (int i = 0; i < Math.min(mediaInStore.size(), 9); i++) {
            MediaStore cell = new MediaStore(mediaInStore.get(i));
            center.add(cell);
        }

        return center;
    }

    public static void main(String[] args) throws DuplicateItemException {
         Store store = new Store();
        // mẫu test
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Philosopher's Stone (2001)", "Fantasy", 3.0f));
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Chamber of Secrets (2002)", "Fantasy", 3.5f));
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Prisoner of Azkaban (2004)", "Fantasy", 5.0f));
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Goblet of Fire (2005)", "Fantasy", 4.5f));
        CompactDisc cd1 = new CompactDisc("Fetch the Bolt Cutters", "Pop", "Fiona Apple", "Fiona Apple", 52, 10.39f);
        store.addMedia(cd1);
        CompactDisc cd2 = new CompactDisc("Future Nostalgia", "Pop", "Dua Lipa", "Various", 37, 9.6f);
        store.addMedia(cd2);
        store.addMedia(new Book("The Hunger Games", "Dystopian", 5.5f));
        store.addMedia(new Book("Catching Fire", "Dystopian", 4.9f));
        store.addMedia(new Book("Mockingjay", "Dystopian", 5.1f));

        new StoreManagerScreen(store);
    }
}