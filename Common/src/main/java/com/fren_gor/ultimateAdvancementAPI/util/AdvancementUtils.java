    /**
     * Returns the default texture path of a block, such as {@code textures/block/stone.png}.
     * <p>The path is built from the material name and isn't checked against the game assets.
     * Some blocks use different file names for their textures (for example, {@code tnt_top.png}).
     *
     * @param material The block material.
     * @return The texture path.
     * @throws IllegalArgumentException If the material is not a block.
     */
    @NotNull
    public static String getBlockTexturePath(@NotNull Material material) {
        Preconditions.checkNotNull(material, "Material is null.");
        Preconditions.checkArgument(material.isBlock(), "Material is not a block.");
        return "textures/block/" + material.getKey().getKey() + ".png";
    }
