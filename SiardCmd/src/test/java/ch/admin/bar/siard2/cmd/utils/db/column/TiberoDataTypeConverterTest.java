// SIARD KR modifications: foalf0083-ncube (2026). See root LICENSE.txt and NOTICE.md.
package ch.admin.bar.siard2.cmd.utils.db.column;

import ch.admin.bar.siard2.api.MetaColumn;
import java.lang.reflect.Proxy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TiberoDataTypeConverterTest {
    private String convert(String type) throws Exception {
        MetaColumn column = (MetaColumn) Proxy.newProxyInstance(
                MetaColumn.class.getClassLoader(), new Class<?>[]{MetaColumn.class},
                (proxy, method, args) -> {
                    if ("getType".equals(method.getName())) return type;
                    if ("getTypeOriginal".equals(method.getName())) return "NUMBER";
                    throw new UnsupportedOperationException(method.getName());
                });
        return new TiberoDataTypeConverter("Tibero", column).getColumnType();
    }

    @Test
    void unspecifiedPrecisionKeepsFractionalValues() throws Exception {
        assertEquals("NUMBER", convert("NUMERIC"));
        assertEquals("NUMBER", convert("DECIMAL"));
    }

    @Test
    void declaredPrecisionAndScaleArePreserved() throws Exception {
        assertEquals("NUMERIC(12, 4)", convert("NUMERIC(12, 4)"));
        assertEquals("NUMERIC(10)", convert("NUMERIC(10)"));
        assertEquals("DECIMAL(6, 3)", convert("DECIMAL(6, 3)"));
    }
}
