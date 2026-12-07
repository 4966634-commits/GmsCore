package com.glyphix.mas.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes9.dex */
public class GxLogger {
    private static GxLogger pmLoggerInstance = new GxLogger();
    FileHandler fileHandler;
    private Logger rootLogger = Logger.getLogger("[Glyphix]");
    private boolean disableFileLog = false;

    public class CustomFormatter extends Formatter {
        private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");

        public CustomFormatter() {
        }

        @Override // java.util.logging.Formatter
        public String format(LogRecord logRecord) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.dateFormat.format(new Date(logRecord.getMillis())));
            sb.append(" 【Thread】 " + Thread.currentThread().getId() + " ");
            sb.append(logRecord.getLevel().getName());
            sb.append(": ");
            sb.append(formatMessage(logRecord));
            sb.append(System.lineSeparator());
            return sb.toString();
        }
    }

    public static GxLogger getInstance() {
        return pmLoggerInstance;
    }

    private String joinArgs(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(" ");
        }
        return sb.toString();
    }

    public void addHandler(Handler handler) throws SecurityException {
        if (handler == null) {
            return;
        }
        this.rootLogger.addHandler(handler);
    }

    public void configureLogger(String str) throws SecurityException {
        if (this.disableFileLog) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        FileHandler fileHandler = new FileHandler(str + "/glyphix%g.log", 5242880, 10, true);
        this.fileHandler = fileHandler;
        fileHandler.setFormatter(new CustomFormatter());
        this.rootLogger.addHandler(this.fileHandler);
    }

    public void debug(String... strArr) {
        this.rootLogger.fine(joinArgs(strArr));
    }

    public void deinit() throws SecurityException {
        FileHandler fileHandler = this.fileHandler;
        if (fileHandler != null) {
            fileHandler.close();
            this.rootLogger.removeHandler(this.fileHandler);
        }
    }

    public void disableInnerLog() throws SecurityException {
        this.disableFileLog = true;
        this.rootLogger.setUseParentHandlers(false);
        FileHandler fileHandler = this.fileHandler;
        if (fileHandler != null) {
            fileHandler.close();
            this.rootLogger.removeHandler(this.fileHandler);
        }
    }

    public void error(String... strArr) {
        this.rootLogger.severe(joinArgs(strArr));
    }

    public void exception(Exception exc) {
        this.rootLogger.log(Level.SEVERE, "", (Throwable) exc);
    }

    public void info(String... strArr) {
        this.rootLogger.info(joinArgs(strArr));
    }

    public void warning(String... strArr) {
        this.rootLogger.warning(joinArgs(strArr));
    }
}
