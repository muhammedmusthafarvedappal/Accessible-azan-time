package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * The app's look in one place: the colours for the light and the dark theme, one set of type
 * sizes, one spacing scale, and the button shape. Every screen calls polish() once, which walks
 * the views it has already built and gives them all the same treatment, so no screen is styled on
 * its own and nothing has to be restyled when a colour changes.
 *
 * polish() only touches how things look. It never changes a word, never adds a content description
 * and never makes a control out of something that was not one, so what TalkBack reads stays exactly
 * what it was.
 */
public class Ui {

    // ---- the colours, one set for each theme ----

    public static int background(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#101312") : Color.parseColor("#F7F4EE");
    }

    public static int surface(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#1A1E1C") : Color.WHITE;
    }

    public static int ink(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#ECEFEA") : Color.parseColor("#1B1C1A");
    }

    public static int muted(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#A7B0A9") : Color.parseColor("#5C635E");
    }

    public static int accent(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#57C9A6") : Color.parseColor("#0F6B57");
    }

    public static int onAccent(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#06231B") : Color.WHITE;
    }

    /** The soft fill behind a button: a tint of the accent, not the accent itself. */
    public static int buttonFill(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#1C2A24") : Color.parseColor("#EAF1EC");
    }

    /** The thin edge around a button, so its shape is clear on the same paper it sits on. */
    public static int buttonEdge(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#2C3B34") : Color.parseColor("#D3E2DA");
    }

    public static int line(Context c) {
        return ThemeMode.isDark(c) ? Color.parseColor("#2A312D") : Color.parseColor("#E2DED4");
    }

    // ---- the spacing scale, in dp ----

    public static final int GAP = 8;
    public static final int PAD = 16;
    public static final int ROW_GAP = 10;

    /** How much bigger or smaller everything is drawn: Small, Medium or Large from Settings. */
    public static int scaleIndex(Context c) {
        int v = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getInt("display_scale", 1);
        if (v < 0) v = 0;
        if (v > 2) v = 2;
        return v;
    }

    public static void setScaleIndex(Context c, int v) {
        if (v < 0) v = 0;
        if (v > 2) v = 2;
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit()
                .putInt("display_scale", v).commit();
    }

    /** Small is a tenth smaller, Large a little under a fifth bigger, Medium exactly as it was. */
    public static float scale(Context c) {
        int v = scaleIndex(c);
        if (v == 0) return 0.9f;
        if (v == 2) return 1.18f;
        return 1f;
    }

    public static int dp(Context c, float v) {
        return (int) (TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v,
                c.getResources().getDisplayMetrics()) * scale(c));
    }

    // ---- type sizes, in sp ----

    public static final float TITLE = 24f;
    public static final float HEADING = 20f;
    public static final float BODY = 17f;
    public static final float SMALL = 15f;

    // ---- the one call a screen makes ----

    /** Styles a whole screen: the background, then every button and every line of text in it. */
    public static void polish(Activity a) {
        View root = a.findViewById(android.R.id.content);
        if (root != null) polish(a, root);
    }

    public static void polish(Context c, View root) {
        if (root == null) return;
        if (root instanceof ScrollView || root instanceof ListView || root instanceof LinearLayout) {
            root.setBackgroundColor(background(c));
        }
        walk(c, root);
    }

    private static void walk(Context c, View v) {
        if (v instanceof Button) {
            styleButton(c, (Button) v);
        } else if (v instanceof EditText) {
            styleEdit(c, (EditText) v);
        } else if (v instanceof TextView) {
            styleText(c, (TextView) v);
        } else if (v instanceof ListView) {
            ListView list = (ListView) v;
            list.setBackgroundColor(background(c));
            list.setDivider(new android.graphics.drawable.ColorDrawable(line(c)));
            list.setDividerHeight(dp(c, 1));
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) walk(c, g.getChildAt(i));
        }
    }

    private static void styleButton(Context c, Button b) {
        b.setAllCaps(false);
        b.setTextSize((BODY + 1f) * scale(c));
        b.setTextColor(accent(c));
        b.setMinHeight(dp(c, 56));
        b.setPadding(dp(c, 18), dp(c, 14), dp(c, 18), dp(c, 14));
        b.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        if (Build.VERSION.SDK_INT >= 21) b.setLetterSpacing(0f);
        b.setBackground(buttonShape(c));
        ViewGroup.LayoutParams lp = b.getLayoutParams();
        if (lp instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) lp).bottomMargin = dp(c, ROW_GAP);
            b.setLayoutParams(lp);
        }
    }

    private static void styleEdit(Context c, EditText e) {
        e.setTextSize(BODY * scale(c));
        e.setTextColor(ink(c));
        e.setHintTextColor(muted(c));
    }

    private static void styleText(Context c, TextView t) {
        float sp = t.getTextSize() / c.getResources().getDisplayMetrics().scaledDensity;
        t.setTextColor(ink(c));
        if (sp >= HEADING) {
            // A line that was already set as a heading keeps its size and is made to look like one.
            t.setTextSize(sp * scale(c));
            t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            t.setLineSpacing(0f, 1.15f);
            if (Build.VERSION.SDK_INT >= 28) t.setAccessibilityHeading(true);
        } else {
            t.setTextSize(BODY * scale(c));
            t.setLineSpacing(0f, 1.35f);
        }
    }

    /**
     * The one button shape: a rounded block in a soft tint of the accent, edged with a thin line so
     * it still reads as a button on the same paper, and a ripple when it is touched. Solid accent is
     * kept for the one button on a screen that does the thing the screen is for.
     */
    public static RippleDrawable buttonShape(Context c) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(buttonFill(c));
        shape.setCornerRadius(dp(c, 14));
        shape.setStroke(dp(c, 1), buttonEdge(c));
        return new RippleDrawable(ColorStateList.valueOf(0x22000000), shape, null);
    }

    /**
     * A small icon at the start of a button's words. It is decoration and nothing more: it carries
     * no content description, it changes no word, and at 20 dp it sits inside a row that already
     * holds a line of text, so no row grows because of it. It is tinted to the accent here, so the
     * same picture is green on the light theme and mint on the dark one.
     */
    public static void icon(Button b, int drawableId) {
        Context c = b.getContext();
        Drawable d = c.getResources().getDrawable(drawableId).mutate();
        d.setColorFilter(accent(c), PorterDuff.Mode.SRC_IN);
        int size = dp(c, 20);
        d.setBounds(0, 0, size, size);
        b.setCompoundDrawablePadding(dp(c, 12));
        b.setCompoundDrawables(d, null, null, null);
    }

    /** The one button on a screen that is the point of the screen, drawn in the accent itself. */
    public static void primary(Button b) {
        Context c = b.getContext();
        b.setTextColor(onAccent(c));
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(accent(c));
        shape.setCornerRadius(dp(c, 14));
        b.setBackground(new RippleDrawable(ColorStateList.valueOf(0x33FFFFFF), shape, null));
    }


    /**
     * A list of plain rows that follows the display size like everything else. The rows are built
     * here rather than taken from the system's own layout, which would keep one size whatever the
     * app is set to.
     */
    public static android.widget.ArrayAdapter<String> listAdapter(final Context c, final java.util.List<String> items) {
        return new android.widget.ArrayAdapter<String>(c, 0, items) {
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView t = new TextView(c);
                t.setText(getItem(position));
                t.setTextSize(BODY * scale(c));
                t.setTextColor(ink(c));
                t.setPadding(dp(c, 16), dp(c, 14), dp(c, 16), dp(c, 14));
                t.setMinHeight(dp(c, 56));
                return t;
            }
        };
    }

    // ---- the Quran reader's three kinds of line ----

    /** The ayah number, small and in the accent colour, above the ayah it belongs to. */
    public static TextView ayahLabel(Context c, String text) {
        TextView t = new TextView(c);
        t.setText(text);
        t.setTextSize((SMALL - 1f) * scale(c));
        t.setTextColor(accent(c));
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(0, 0, 0, dp(c, 4));
        return t;
    }

    /** The Arabic itself: the largest type on the screen, right to left, with room to breathe. */
    public static TextView arabic(Context c, String text) {
        TextView t = new TextView(c);
        t.setText(text);
        t.setTextSize(28f * scale(c));
        t.setTextColor(ink(c));
        t.setLineSpacing(dp(c, 6), 1.25f);
        t.setGravity(Gravity.END);
        t.setTextDirection(View.TEXT_DIRECTION_RTL);
        t.setPadding(0, 0, 0, dp(c, 8));
        return t;
    }

    /** The meaning under it, smaller and quieter, so the two are never confused for each other. */
    public static TextView meaning(Context c, String text) {
        TextView t = new TextView(c);
        t.setText(text);
        t.setTextSize(BODY * scale(c));
        t.setTextColor(muted(c));
        t.setLineSpacing(dp(c, 2), 1.4f);
        return t;
    }
}
