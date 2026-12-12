package dev.wyck.misc;

import dev.wyck.annotations.AsOf;
import org.jspecify.annotations.NullMarked;

/**
 * A position sampled in an outgoing chunk. Block sampling uses exact world coordinates.
 * Quart sampling uses the minimum block coordinates of each 4 by 4 by 4 biome cell.
 *
 * @param chunkLocation the containing chunk
 * @param blockX the world block X
 * @param blockY the world block Y
 * @param blockZ the world block Z
 * @param localBlockY the block Y relative to the bottom of the chunk column
 * @see dev.wyck.renderer.packet.data.BiomeResolution
 * @since 3.3.0
 * @version 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("3.3.0")
public record BiomePosition(ChunkLocation chunkLocation, int blockX, int blockY, int blockZ, int localBlockY) {

    /**
     * Creates a position at the minimum block coordinates of a quart cell.
     * @param chunkLocation the containing chunk
     * @param quartX the world quart X
     * @param quartY the world quart Y
     * @param quartZ the world quart Z
     * @param localQuartX the chunk-relative quart X
     * @param localQuartY the column-relative quart Y
     * @param localQuartZ the chunk-relative quart Z
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public BiomePosition(ChunkLocation chunkLocation, int quartX, int quartY, int quartZ,
                         int localQuartX, int localQuartY, int localQuartZ) {
        this(chunkLocation, quartX << 2, quartY << 2, quartZ << 2, localQuartY << 2);
    }

    /**
     * Gets the block X within this chunk.
     * @return the local block X from 0 through 15
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int localBlockX() {
        return blockX - (chunkLocation.x() << 4);
    }

    /**
     * Gets the block Z within this chunk.
     * @return the local block Z from 0 through 15
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int localBlockZ() {
        return blockZ - (chunkLocation.z() << 4);
    }

    /**
     * Gets the world quart X containing this block.
     * @return the world quart X
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int quartX() {
        return blockX >> 2;
    }

    /**
     * Gets the world quart Y containing this block.
     * @return the world quart Y
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int quartY() {
        return blockY >> 2;
    }

    /**
     * Gets the world quart Z containing this block.
     * @return the world quart Z
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int quartZ() {
        return blockZ >> 2;
    }

    /**
     * Gets the chunk-relative quart X containing this block.
     * @return the chunk-relative quart X
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int localQuartX() {
        return localBlockX() >> 2;
    }

    /**
     * Gets the column-relative quart Y containing this block.
     * @return the column-relative quart Y
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int localQuartY() {
        return localBlockY() >> 2;
    }

    /**
     * Gets the chunk-relative quart Z containing this block.
     * @return the chunk-relative quart Z
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public int localQuartZ() {
        return localBlockZ() >> 2;
    }

    /**
     * Creates a position from block coordinates relative to a chunk column.
     * @param chunkLocation the containing chunk
     * @param minY the world's minimum build height in blocks
     * @param x the chunk-relative block X
     * @param y the column-relative block Y
     * @param z the chunk-relative block Z
     * @return the exact block position
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    public static BiomePosition fromLocalBlock(ChunkLocation chunkLocation, int minY, int x, int y, int z) {
        return new BiomePosition(chunkLocation, (chunkLocation.x() << 4) + x, minY + y, (chunkLocation.z() << 4) + z, y);
    }

    /**
     * Creates a biome-cell position from chunk-relative quart coordinates.
     * @param chunkLocation the containing chunk
     * @param minQuartY the world's minimum build height in quart coordinates
     * @param localQuartX the chunk-relative quart X
     * @param localQuartY the column-relative quart Y
     * @param localQuartZ the chunk-relative quart Z
     * @return the biome-cell position
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public static BiomePosition fromLocalQuart(ChunkLocation chunkLocation, int minQuartY, int localQuartX, int localQuartY, int localQuartZ) {
        return fromLocalBlock(chunkLocation, minQuartY << 2, localQuartX << 2, localQuartY << 2, localQuartZ << 2);
    }

    /**
     * Creates a position at the supplied world block coordinates.
     * @param chunkLocation the containing chunk
     * @param minQuartY the world's minimum build height in quart coordinates
     * @param blockX the world block X
     * @param blockY the world block Y
     * @param blockZ the world block Z
     * @return the exact block position
     * @since 3.3.0
     */
    @AsOf("3.3.0")
    public static BiomePosition fromBlock(ChunkLocation chunkLocation, int minQuartY, int blockX, int blockY, int blockZ) {
        return new BiomePosition(chunkLocation, blockX, blockY, blockZ, blockY - (minQuartY << 2));
    }
}
