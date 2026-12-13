package com.nicolasgarland.pentaingredients.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;

public class RulesDialog extends Dialog {
	
	Skin skin;

    public RulesDialog(Skin skin, FileHandle mdFile) {
        super("Règles du jeu", skin);
        this.skin = skin;

        Table content = new Table(skin);
        content.pad(10);

        for (String line : mdFile.readString().split("\n")) {
            line = line.trim();
            if (line.isEmpty()) {
                content.row().padBottom(8);
            } else if (line.startsWith("### ")) {
                addLabel(content, "[#FFC107]" + line.substring(4) + "[]", 16, true);
            } else if (line.startsWith("## ") || line.startsWith("# ")) {
                addLabel(content, "[#FFC107]" + line.replaceFirst("#+ ", "") + "[]", 20, true);
            } else if (line.startsWith("- ")) {
                addLabel(content, "  •  " + inline(line.substring(2)), 14, false);
            } else {
                addLabel(content, inline(line), 14, false);
            }
        }

        ScrollPane scroller = new ScrollPane(content, skin);
        scroller.setScrollingDisabled(true, false);

        getContentTable().add(scroller).width(450).height(320).pad(8);
        button("Compris !");
    }

    /** Convertit **gras** en markup libGDX. */
    private static String inline(String s) {
        return s.replaceAll("\\*\\*(.+?)\\*\\*", "[B]$1[]");
    }

    private void addLabel(Table table, String text, int fontSize, boolean isTitle) {
        Label l = new Label(text, skin);
        l.setWrap(true);
        l.setAlignment(Align.left);
        l.setFontScale(fontSize / 14f);
        table.add(l).left().width(420).padBottom(isTitle ? 4 : 2).row();
    }
}