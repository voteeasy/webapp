package de.voteeasy.settings.tenant;

public enum SettingType {
    NUMERIC,
    ALPHANUMERIC,
    UUID;

    /**
     * Parses the given type string into a SettingType enum value.
     * If the type is {@code null} or does not match any enum value, it defaults to {@code ALPHANUMERIC}.
     * @param type the type string to parse.
     * @return the corresponding SettingType enum value,
     * or {@code ALPHANUMERIC} if the type is {@code null} or invalid.
     */
    public static SettingType parseWithDefault(final String type) {
        if(type == null) {
            return ALPHANUMERIC;
        }

        try {
            return SettingType.valueOf(type);
        } catch (final IllegalArgumentException e) {
            return ALPHANUMERIC;
        }
    }

}
