package ro.fr33styler.arcade.engine.storage.database.sql;

import java.sql.PreparedStatement;

public interface PreparedStatementConsumer {
   void accept(PreparedStatement var1) throws java.sql.SQLException;
}
