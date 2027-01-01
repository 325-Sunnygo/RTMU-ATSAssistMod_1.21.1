package jp.kaiz.atsassistmod.ifttt;

/** 本家 jp.ngt.rtm.modelpack.state.DataType と同じ並び (IFTTT の DataMap 条件/アクション用)。 */
public enum DataType {
    BOOLEAN("Boolean"),
    DOUBLE("Double"),
    INT("Int"),
    STRING("String"),
    VEC("Vec"),
    HEX("Hex");

    public final String key;

    DataType(String key) {
        this.key = key;
    }

    public static DataType byName(String name) {
        try {
            return DataType.valueOf(name);
        } catch (IllegalArgumentException e) {
            return STRING;
        }
    }
}
