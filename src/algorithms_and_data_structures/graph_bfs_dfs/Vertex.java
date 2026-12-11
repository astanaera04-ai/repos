package algorithms_and_data_structures.graph_bfs_dfs;

public class Vertex {
    private int id;

    public Vertex(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "V" + id;
    }
}
