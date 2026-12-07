package r0;

import android.content.ContextWrapper;
import android.content.res.AssetManager;
import com.badlogic.gdx.Files;
import com.oplus.aiunit.vision.mb0;
import com.oplus.aiunit.vision.nb0;
import com.oplus.aiunit.vision.rm7;
import java.io.File;

/* loaded from: classes9.dex */
public class v implements nb0 {
    public final String a;
    public final String b;
    public final AssetManager c;

    public v(AssetManager assetManager, ContextWrapper contextWrapper, boolean z) {
        this.c = assetManager;
        String absolutePath = contextWrapper.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath + "/";
        }
        this.b = absolutePath;
        if (z) {
            this.a = f(contextWrapper);
        } else {
            this.a = null;
        }
    }

    @Override // com.badlogic.gdx.Files
    public rm7 a(String str) {
        return new mb0(this.c, str, Files.FileType.Internal);
    }

    @Override // com.badlogic.gdx.Files
    public String b() {
        return this.b;
    }

    @Override // com.badlogic.gdx.Files
    public rm7 c(String str, Files.FileType fileType) {
        return new mb0(fileType == Files.FileType.Internal ? this.c : null, str, fileType);
    }

    @Override // com.badlogic.gdx.Files
    public String d() {
        return this.a;
    }

    @Override // com.badlogic.gdx.Files
    public rm7 e(String str) {
        return new mb0((AssetManager) null, str, Files.FileType.Classpath);
    }

    public String f(ContextWrapper contextWrapper) {
        File externalFilesDir = contextWrapper.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        String absolutePath = externalFilesDir.getAbsolutePath();
        if (absolutePath.endsWith("/")) {
            return absolutePath;
        }
        return absolutePath + "/";
    }
}
