package e3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.regex.Pattern;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Pattern f7739a = Pattern.compile("([a-zA-Z0-9!@#$^&*\\(\\)~\\{\\}:\",\\.<>/]+)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int[] f7740b = {0, 128};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int[] f7741c = {0, 64};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f7742d = {0, 32};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int[] f7743e = {0, 16};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int[] f7744f = {0, 8};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int[] f7745g = {0, 4};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int[] f7746h = {0, 2};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int[][] f7747i = {new int[]{0, 128, 32, 160, 8, 136, 40, 168, 2, 130, 34, 162, 10, 138, 42, 170}, new int[]{192, 64, 224, 96, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 72, 232, 104, 194, 66, 226, 98, 202, 74, 234, 106}, new int[]{48, 176, 16, 144, 56, 184, 24, 152, 50, 178, 18, 146, 58, 186, 26, 154}, new int[]{240, 112, 208, 80, 248, 120, 216, 88, 242, 114, 210, 82, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 122, 218, 90}, new int[]{12, 140, 44, 172, 4, 132, 36, 164, 14, 142, 46, 174, 6, 134, 38, 166}, new int[]{204, 76, 236, 108, 196, 68, 228, 100, 206, 78, 238, 110, 198, 70, 230, 102}, new int[]{60, 188, 28, 156, 52, SubsamplingScaleImageView.ORIENTATION_180, 20, 148, 62, 190, 30, 158, 54, 182, 22, 150}, new int[]{252, 124, 220, 92, 244, 116, 212, 84, 254, WebSocketProtocol.PAYLOAD_SHORT, 222, 94, 246, 118, 214, 86}, new int[]{3, 131, 35, 163, 11, 139, 43, 171, 1, 129, 33, 161, 9, 137, 41, 169}, new int[]{195, 67, 227, 99, 203, 75, 235, 107, 193, 65, 225, 97, 201, 73, 233, 105}, new int[]{51, 179, 19, 147, 59, 187, 27, 155, 49, 177, 17, 145, 57, 185, 25, 153}, new int[]{243, 115, 211, 83, 251, 123, 219, 91, 241, 113, 209, 81, 249, 121, 217, 89}, new int[]{15, 143, 47, 175, 7, 135, 39, 167, 13, 141, 45, 173, 5, 133, 37, 165}, new int[]{207, 79, 239, 111, 199, 71, 231, 103, 205, 77, 237, 109, 197, 69, 229, 101}, new int[]{63, 191, 31, 159, 55, 183, 23, 151, 61, 189, 29, 157, 53, 181, 21, 149}, new int[]{254, 127, 223, 95, 247, 119, 215, 87, 253, 125, 221, 93, 245, 117, 213, 85}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int[][] f7748j = {new int[]{0, 32, 8, 40, 2, 34, 10, 42}, new int[]{48, 16, 56, 24, 50, 18, 58, 26}, new int[]{12, 44, 4, 36, 14, 46, 6, 38}, new int[]{60, 28, 52, 20, 62, 30, 54, 22}, new int[]{3, 35, 11, 43, 1, 33, 9, 41}, new int[]{51, 19, 59, 27, 49, 17, 57, 25}, new int[]{15, 47, 7, 39, 13, 45, 5, 37}, new int[]{63, 31, 55, 23, 61, 29, 53, 21}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f7749k = 48;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Integer[] f7750l = {1569, 1570, 1571, 1572, 1573, 1574, 1575, 1576, 1577, 1578, 1579, 1580, 1581, 1582, 1583, 1584, 1585, 1586, 1587, 1588, 1589, 1590, 1591, 1592, 1593, 1594, 1601, 1602, 1603, 1604, 1605, 1606, 1607, 1608, 1609, 1610, 17442, 17443, 17445, 17447};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Integer[][] f7751m = {new Integer[]{65152, 65152, 65152, 65152}, new Integer[]{65153, 65154, 65153, 65154}, new Integer[]{65155, 65156, 65155, 65156}, new Integer[]{65157, 65157, 65157, 65157}, new Integer[]{65149, 65149, 65149, 65149}, new Integer[]{65163, 65163, 65163, 65163}, new Integer[]{65165, 65166, 65165, 65166}, new Integer[]{65167, 65167, 65169, 65169}, new Integer[]{65171, 65171, 65171, 65171}, new Integer[]{65173, 65173, 65175, 65175}, new Integer[]{65177, 65177, 65179, 65179}, new Integer[]{65181, 65181, 65183, 65183}, new Integer[]{65185, 65185, 65187, 65187}, new Integer[]{65189, 65189, 65191, 65191}, new Integer[]{65193, 65193, 65193, 65193}, new Integer[]{65195, 65195, 65195, 65195}, new Integer[]{65197, 65197, 65197, 65197}, new Integer[]{65199, 65199, 65199, 65199}, new Integer[]{65201, 65201, 65203, 65203}, new Integer[]{65205, 65205, 65207, 65207}, new Integer[]{65209, 65209, 65211, 65211}, new Integer[]{65213, 65213, 65215, 65215}, new Integer[]{65217, 65217, 65217, 65217}, new Integer[]{65221, 65221, 65221, 65221}, new Integer[]{65225, 65226, 65227, 65228}, new Integer[]{65229, 65230, 65231, 65232}, new Integer[]{65233, 65233, 65235, 65235}, new Integer[]{65237, 65237, 65239, 65239}, new Integer[]{65241, 65241, 65243, 65243}, new Integer[]{65245, 65245, 65247, 65247}, new Integer[]{65249, 65249, 65251, 65251}, new Integer[]{65253, 65253, 65255, 65255}, new Integer[]{65257, 65257, 65259, 65259}, new Integer[]{65261, 65261, 65261, 65261}, new Integer[]{65263, 65264, 65263, 65264}, new Integer[]{65265, 65266, 65267, 65267}, new Integer[]{65269, 65270, 65269, 65270}, new Integer[]{65271, 65272, 65271, 65272}, new Integer[]{65273, 65274, 65273, 65274}, new Integer[]{65275, 65276, 65275, 65276}};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static Integer[] f7752n = {1574, 1576, 1578, 1579, 1580, 1581, 1582, 1587, 1588, 1589, 1590, 1591, 1592, 1593, 1594, 1600, 1601, 1602, 1603, 1604, 1605, 1606, 1607, 1610};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static Integer[] f7753o = {1570, 1571, 1572, 1573, 1574, 1575, 1576, 1577, 1578, 1579, 1580, 1581, 1582, 1583, 1584, 1585, 1586, 1587, 1588, 1589, 1590, 1591, 1592, 1593, 1594, 1600, 1601, 1602, 1603, 1604, 1605, 1606, 1607, 1608, 1609, 1610};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[][] f7754p = {new int[]{0, 0, 0}, new int[]{255, 255, 255}};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f7755q = 1;

    public static Bitmap a(Bitmap bitmap, int i7, int i8) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i7 / width, i8 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        matrix.reset();
        return bitmapCreateBitmap;
    }
}
