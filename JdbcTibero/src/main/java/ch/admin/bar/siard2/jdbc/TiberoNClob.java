// SIARD KR modifications: foalf0083-ncube (2026). See root LICENSE.txt and NOTICE.md.
package ch.admin.bar.siard2.jdbc;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.NClob;
import java.sql.SQLException;

/** Tibero NCLOB 래퍼. 동작은 {@link TiberoClob}과 같고 타입만 {@link NClob}을 유지한다. */
public class TiberoNClob extends TiberoClob implements NClob {

    public TiberoNClob(NClob nclobWrapped) {
        super(nclobWrapped);
    }

    /** Tibero 드라이버의 NCLOB ASCII 스트림은 읽을 때 ClassCastException 이 나서 읽어 둔 문자열로 만든다. */
    @Override
    public InputStream getAsciiStream() throws SQLException {
        return new ByteArrayInputStream(materialize().getBytes(StandardCharsets.US_ASCII));
    }
}
