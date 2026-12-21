import java.util.*;

interface Iterator<T>{
    boolean hasNext();
    T next();
}

interface Iterable<T>{
    Iterator<T> getIterator();
}

class LinkedList implements Iterable{

    public int data;
    public LinkedList next;

    public LinkedList(int data){
        this.data = data;
        this.next = null;
    }

    @Override
    public Iterator getIterator() {
        return new LinkedListIterator(this);
    }
}

class LinkedListIterator implements Iterator{

    private LinkedList linkedList;

    public LinkedListIterator(LinkedList linkedList){
        this.linkedList = linkedList;
    }
    @Override
    public boolean hasNext() {
        return linkedList != null;
    }

    @Override
    public LinkedList next() {

        LinkedList returnVal = linkedList;
        linkedList = linkedList.next;
        return returnVal;
    }
}

class BinaryTree implements Iterable {

    public int data;
    public BinaryTree left;
    public BinaryTree right;

    public BinaryTree(int data){
        this.data = data;
        left = null;
        right = null;
    }

    @Override
    public Iterator getIterator() {
        return new BinaryTreeIterator(this);
    }

}

class BinaryTreeIterator implements Iterator{

    private BinaryTree binaryTree;
    private Deque<BinaryTree> stk = new ArrayDeque<>();

    public BinaryTreeIterator(BinaryTree binaryTree){
        this.binaryTree = binaryTree;
        pushLeft(binaryTree);
    }

    void pushLeft(BinaryTree node){
        while(node!=null){
            stk.push(node);
            node = node.left;
        }
    }

    @Override
    public boolean hasNext() {
        return !stk.isEmpty();
    }

    @Override
    public BinaryTree next() {

        BinaryTree returnNode = stk.peek();
        stk.pop();
        if(returnNode.right!=null){
            pushLeft(returnNode.right);
        }
        return returnNode;
    }
}

class Song{
    public String songName;
    public Song(String songName){
        this.songName = songName;
    }
}

class PlayList implements Iterable{

    public List<Song> songList = new ArrayList<>();

    public void addSong(Song song){
        songList.add(song);
    }

    @Override
    public Iterator getIterator() {
        return new PlayListIterator(this);
    }
}

class PlayListIterator implements Iterator{

    private PlayList playList;
    private List<Song> songList;
    private int ind = 0;

    public PlayListIterator(PlayList playList){
        this.playList = playList;
        this.songList = playList.songList;
    }
    @Override
    public boolean hasNext() {
        if(ind<songList.size())return true;
        return false;
    }

    @Override
    public Song next() {
        Song returnSong = null;
        if(ind<songList.size()){
            returnSong = songList.get(ind);
            ind++;
        }
        return returnSong;
    }
}

class Main{
    public static void main(String[] args){
        LinkedList list = new LinkedList(1);
        list.next = new LinkedList(2);
        list.next.next = new LinkedList(3);
        list.next.next.next = new LinkedList(4);

        LinkedListIterator linkedListIterator = new LinkedListIterator(list);

        System.out.println("Linked list:");
        while(linkedListIterator.hasNext()){
            int node = linkedListIterator.next().data;
            System.out.print(node + " ");
        }

        BinaryTree binaryTree = new BinaryTree(1);
        binaryTree.left = new BinaryTree(2);
        binaryTree.right = new BinaryTree(3);
        binaryTree.left.left = new BinaryTree(4);
        binaryTree.left.right = new BinaryTree(5);
        binaryTree.left.right.left = new BinaryTree(6);
        binaryTree.left.right.left.right = new BinaryTree(7);
        binaryTree.right.right = new BinaryTree(8);
        binaryTree.right.right.left = new BinaryTree(9);
        binaryTree.right.right.right = new BinaryTree(10);

        BinaryTreeIterator binaryTreeIterator = new BinaryTreeIterator(binaryTree);

        System.out.println("\n Binary Tree Inorder Traversal:");

        while(binaryTreeIterator.hasNext()){
            int node = binaryTreeIterator.next().data;
            System.out.print(node + " ");
        }

        Song s1 = new Song("Never gonna give you up");
        Song s2 = new Song("Billie Jean");
        Song s3 = new Song("Beat it");

        PlayList playList = new PlayList();
        playList.addSong(s1);
        playList.addSong(s2);
        playList.addSong(s3);

        PlayListIterator playListIterator = new PlayListIterator(playList);
        System.out.println("\n Playlist Songs:");

        while(playListIterator.hasNext()){
            String songName = playListIterator.next().songName;
            System.out.print(songName + ", ");
        }
    }
}