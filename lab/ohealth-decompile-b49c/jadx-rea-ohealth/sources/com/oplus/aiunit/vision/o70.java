package com.oplus.aiunit.vision;

import androidx.annotation.MainThread;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.photo.bean.ImageFolder;
import com.heytap.health.photo.bean.ImageItem;
import com.heytap.health.photo.photo.AlbumImageSource;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class o70 implements AlbumImageSource.b, bd1 {
    public i70 i;
    public AlbumImageSource j;

    public o70(i70 i70Var) {
        this.i = i70Var;
    }

    @MainThread
    public void O() {
        AlbumImageSource albumImageSource = this.j;
        if (albumImageSource != null) {
            albumImageSource.g();
        }
    }

    @Override // com.heytap.health.photo.photo.AlbumImageSource.b
    public void b(List<ImageFolder> list) {
        if (this.i == null || list == null || list.size() <= 0) {
            return;
        }
        this.i.i(list);
        ArrayList<ImageItem> arrayList = list.get(0).mImages;
        i70 i70Var = this.i;
        if (i70Var != null) {
            i70Var.f(arrayList);
        }
    }

    public void u() {
        if (this.i != null) {
            this.j = new AlbumImageSource((FragmentActivity) this.i, this);
        }
    }
}
