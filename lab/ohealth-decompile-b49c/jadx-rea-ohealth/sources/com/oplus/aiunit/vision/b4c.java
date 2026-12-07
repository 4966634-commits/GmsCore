package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

@TargetApi(19)
/* loaded from: classes9.dex */
public class b4c implements mae, tj8 {
    public final String d;
    public final MergePaths f;
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final List<mae> e = new ArrayList();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b4c(MergePaths mergePaths) {
        this.d = mergePaths.c();
        this.f = mergePaths;
    }

    @Override // com.oplus.aiunit.vision.tj8
    public void b(ListIterator<s54> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            s54 s54VarPrevious = listIterator.previous();
            if (s54VarPrevious instanceof mae) {
                this.e.add((mae) s54VarPrevious);
                listIterator.remove();
            }
        }
    }

    public final void d() {
        for (int i = 0; i < this.e.size(); i++) {
            this.c.addPath(this.e.get(i).getPath());
        }
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).e(list, list2);
        }
    }

    @TargetApi(19)
    public final void f(Path.Op op) {
        this.b.reset();
        this.a.reset();
        for (int size = this.e.size() - 1; size >= 1; size--) {
            mae maeVar = this.e.get(size);
            if (maeVar instanceof u54) {
                u54 u54Var = (u54) maeVar;
                List<mae> listK = u54Var.k();
                for (int size2 = listK.size() - 1; size2 >= 0; size2--) {
                    Path path = listK.get(size2).getPath();
                    path.transform(u54Var.l());
                    this.b.addPath(path);
                }
            } else {
                this.b.addPath(maeVar.getPath());
            }
        }
        mae maeVar2 = this.e.get(0);
        if (maeVar2 instanceof u54) {
            u54 u54Var2 = (u54) maeVar2;
            List<mae> listK2 = u54Var2.k();
            for (int i = 0; i < listK2.size(); i++) {
                Path path2 = listK2.get(i).getPath();
                path2.transform(u54Var2.l());
                this.a.addPath(path2);
            }
        } else {
            this.a.set(maeVar2.getPath());
        }
        this.c.op(this.a, this.b, op);
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        this.c.reset();
        if (this.f.d()) {
            return this.c;
        }
        int i = a.a[this.f.b().ordinal()];
        if (i == 1) {
            d();
        } else if (i == 2) {
            f(Path.Op.UNION);
        } else if (i == 3) {
            f(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            f(Path.Op.INTERSECT);
        } else if (i == 5) {
            f(Path.Op.XOR);
        }
        return this.c;
    }
}
