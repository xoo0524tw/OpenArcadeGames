package ro.fr33styler.arcade.api.engine.util;

import java.io.PrintWriter;
import java.io.Writer;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.ConsoleCommandSender;
import ro.fr33styler.arcade.api.engine.util.BasicLogger.ConsoleSenderWriter;

public final class BasicLogger {
   private static final ConsoleCommandSender CONSOLE_SENDER = Bukkit.getConsoleSender();
   private final String name;
   private final BasicLogger parent;

   public BasicLogger(String var1) {
      this(var1, null);
   }

   public BasicLogger(String var1, BasicLogger var2) {
      this.name = "[" + var1 + "] ";
      this.parent = var2;
   }

   public void sendWarn(String var1) {
      var1 = this.name.concat(var1);
      if (this.parent == null) {
         CONSOLE_SENDER.sendMessage(ChatColor.YELLOW + var1);
      } else {
         this.parent.sendWarn(var1);
      }
   }

   public void sendWarn(String var1, Exception var2) {
      this.sendWarn(var1);
      var2.printStackTrace(new PrintWriter(new ConsoleSenderWriter(this::sendWarn)));
   }

   public void sendError(String var1) {
      var1 = this.name.concat(var1);
      if (this.parent == null) {
         CONSOLE_SENDER.sendMessage(ChatColor.RED + var1);
      } else {
         this.parent.sendError(var1);
      }
   }

   public void sendError(String var1, Exception var2) {
      this.sendError(var1);
      var2.printStackTrace(new PrintWriter(new ConsoleSenderWriter(this::sendError)));
   }

   public void sendInfo(String var1) {
      var1 = this.name.concat(var1);
      if (this.parent == null) {
         CONSOLE_SENDER.sendMessage(ChatColor.GREEN + var1);
      } else {
         this.parent.sendInfo(var1);
      }
   }

   public void sendInfo(String var1, Exception var2) {
      this.sendInfo(var1);
      var2.printStackTrace(new PrintWriter(new ConsoleSenderWriter(this::sendInfo)));
   }

   static class ConsoleSenderWriter extends Writer {
      private final Consumer<String> logger;
      private final StringBuilder buffer = new StringBuilder();

      public ConsoleSenderWriter(Consumer<String> logger) {
         this.logger = logger;
      }

      @Override
      public void write(char[] chars, int offset, int length) {
         for (int i = 0; i < length; i++) {
            char c = chars[offset + i];
            if (c != '\n' && c != '\r') {
               this.checkForLineBreak();
            }
            this.buffer.append(chars[offset + i]);
         }
      }

      private void checkForLineBreak() {
         if (!this.buffer.isEmpty()) {
            char c = this.buffer.charAt(this.buffer.length() - 1);
            if (this.buffer.length() >= 2 && this.buffer.charAt(this.buffer.length() - 2) == '\r' && c == '\n') {
               this.buffer.setLength(this.buffer.length() - 2);
               this.logger.accept(this.buffer.toString());
               this.buffer.setLength(0);
            } else if (c == '\n' || c == '\r') {
               this.buffer.setLength(this.buffer.length() - 1);
               this.logger.accept(this.buffer.toString());
               this.buffer.setLength(0);
            }
         }
      }

      @Override
      public void flush() {
         this.logger.accept(this.buffer.toString());
      }

      @Override
      public void close() {
         this.buffer.setLength(0);
      }
   }
}
