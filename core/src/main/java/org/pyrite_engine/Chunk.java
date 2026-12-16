package org.pyrite_engine;

public class Chunk {

    //private short[] blocks;
    
    public static final int CHUNK_SIZE = 32;

    private final short[] blocks = new short[CHUNK_SIZE * CHUNK_SIZE * CHUNK_SIZE];

    public Chunk() {
        //blocks = new short[CHUNK_SIZE * CHUNK_SIZE * CHUNK_SIZE];
    }

    private int index(int x, int y, int z) {
        return x + CHUNK_SIZE * (z + CHUNK_SIZE * y);
    }

    public void setBlock(int x, int y, int z, short block) {
        blocks[index(x, y, z)] = block;
    }

    public short getBlock(int x, int y, int z) {
        return blocks[index(x, y, z)];
    }

    public void generateMesh() {}

    
}
