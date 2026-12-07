package com.google.common.io;

import com.oplus.aiunit.vision.np7;
import com.oplus.aiunit.vision.wse;
import java.io.File;

/* loaded from: classes4.dex */
enum Files$FilePredicate implements wse<File> {
    IS_DIRECTORY { // from class: com.google.common.io.Files$FilePredicate.1
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }

        @Override // com.google.common.io.Files$FilePredicate, com.oplus.aiunit.vision.wse
        public boolean apply(File file) {
            return file.isDirectory();
        }
    },
    IS_FILE { // from class: com.google.common.io.Files$FilePredicate.2
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }

        @Override // com.google.common.io.Files$FilePredicate, com.oplus.aiunit.vision.wse
        public boolean apply(File file) {
            return file.isFile();
        }
    };

    @Override // com.oplus.aiunit.vision.wse
    public abstract /* synthetic */ boolean apply(File file);

    /* synthetic */ Files$FilePredicate(np7 np7Var) {
        this();
    }
}
