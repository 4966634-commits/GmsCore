package com.oplus.aiunit.vision;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* loaded from: classes9.dex */
public abstract class ta6 {
    public static final ta6 a = new a();
    public static final ta6 b = new b();
    public static final ta6 c = new c();
    public static final ta6 d = new d();
    public static final ta6 e = new e();

    public class a extends ta6 {
        @Override // com.oplus.aiunit.vision.ta6
        public boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class b extends ta6 {
        @Override // com.oplus.aiunit.vision.ta6
        public boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean b() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class c extends ta6 {
        @Override // com.oplus.aiunit.vision.ta6
        public boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean b() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class d extends ta6 {
        @Override // com.oplus.aiunit.vision.ta6
        public boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class e extends ta6 {
        @Override // com.oplus.aiunit.vision.ta6
        public boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.oplus.aiunit.vision.ta6
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
