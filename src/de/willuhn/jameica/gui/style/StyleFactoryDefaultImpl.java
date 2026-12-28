/**********************************************************************
 *
 * Copyright (c) 2004 Olaf Willuhn
 * All rights reserved.
 * 
 * This software is copyrighted work licensed under the terms of the
 * Jameica License.  Please consult the file "LICENSE" for details. 
 *
 **********************************************************************/
package de.willuhn.jameica.gui.style;

import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.Text;

import de.willuhn.jameica.gui.util.Font;

/**
 * Default-Implementierung der Style-Factory.
 */
public class StyleFactoryDefaultImpl implements StyleFactory
{

  /**
   * Faerbt einen nativen Button theme-gerecht. Im Light Mode erst nach
   * der Realisierung (wie GUI.refreshWidgets): Unmittelbar nach der
   * Erzeugung erzeugt ein expliziter Hintergrund auf nativen macOS-
   * Buttons eine schwarze Umrandung, die native Systemfarbe (242)
   * eine hellgraue.
   */
  private static void colorButton(final Button b)
  {
    if (de.willuhn.jameica.gui.util.ThemeManager.isDarkMode())
    {
      b.setBackground(de.willuhn.jameica.gui.util.Color.BACKGROUND.getSWTColor());
      b.setForeground(de.willuhn.jameica.gui.util.Color.FOREGROUND.getSWTColor());
    }
    else
    {
      de.willuhn.jameica.gui.GUI.getDisplay().asyncExec(new Runnable()
      {
        public void run()
        {
          if (b.isDisposed() || de.willuhn.jameica.gui.util.ThemeManager.isDarkMode())
            return;
          b.setBackground(new org.eclipse.swt.graphics.Color(de.willuhn.jameica.gui.GUI.getDisplay(), new org.eclipse.swt.graphics.RGB(255, 255, 255)));
          b.setForeground(new org.eclipse.swt.graphics.Color(de.willuhn.jameica.gui.GUI.getDisplay(), new org.eclipse.swt.graphics.RGB(0, 0, 0)));
        }
      });
    }
  }

  /**
   * Faerbt Eingabefelder (Text, TextArea, Combo) erst nach der
   * Realisierung explizit ein - wie bei Buttons. Sofortiges Setzen
   * nach der Erzeugung erzeugt auf nativen macOS-Controls eine
   * graue/schwarze Umrandung und greift auf veralteten
   * Theme-Cache-Werten.
   */
  private static void colorInput(final org.eclipse.swt.widgets.Control c)
  {
    de.willuhn.jameica.gui.GUI.getDisplay().asyncExec(new Runnable()
    {
      public void run()
      {
        if (c.isDisposed())
          return;
        org.eclipse.swt.graphics.RGB bg = de.willuhn.jameica.gui.util.ThemeManager.isDarkMode()
            ? new org.eclipse.swt.graphics.RGB(45, 45, 45) : new org.eclipse.swt.graphics.RGB(255, 255, 255);
        org.eclipse.swt.graphics.RGB fg = de.willuhn.jameica.gui.util.ThemeManager.isDarkMode()
            ? new org.eclipse.swt.graphics.RGB(235, 235, 235) : new org.eclipse.swt.graphics.RGB(0, 0, 0);
        c.setBackground(new org.eclipse.swt.graphics.Color(de.willuhn.jameica.gui.GUI.getDisplay(), bg));
        c.setForeground(new org.eclipse.swt.graphics.Color(de.willuhn.jameica.gui.GUI.getDisplay(), fg));
      }
    });
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createButton(org.eclipse.swt.widgets.Composite)
   */
  public Button createButton(Composite parent)
  {
    Button button = new Button(parent,SWT.PUSH);
    button.setFont(Font.DEFAULT.getSWTFont());
    colorButton(button);
    return button;
  }
  
  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createCheckbox(org.eclipse.swt.widgets.Composite)
   */
  public Button createCheckbox(Composite parent)
  {
    Button check = new Button(parent,SWT.CHECK);
    check.setFont(Font.DEFAULT.getSWTFont());
    colorButton(check);
    return check;
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createText(org.eclipse.swt.widgets.Composite)
   */
  public Text createText(Composite parent)
  {
    Text text = new Text(parent,SWT.BORDER | SWT.SINGLE);
    text.setFont(Font.DEFAULT.getSWTFont());
    colorInput(text);
    return text;
  }
  
  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createText(org.eclipse.swt.widgets.Composite, int)
   */
  public Text createText(Composite parent, int style)
  {
    Text text = new Text(parent,SWT.BORDER | style);
    text.setFont(Font.DEFAULT.getSWTFont());
    colorInput(text);
    return text;
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createTextArea(org.eclipse.swt.widgets.Composite)
   */
  public Text createTextArea(Composite parent)
  {
    Text text = new Text(parent,SWT.BORDER | SWT.MULTI | SWT.WRAP | SWT.V_SCROLL);
    text.setFont(Font.DEFAULT.getSWTFont());
    colorInput(text);
    return text;
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createCombo(org.eclipse.swt.widgets.Composite, int)
   */
  public Combo createCombo(Composite parent, int style)
  {
    Combo combo = new Combo(parent,SWT.BORDER | style);
    combo.setFont(Font.DEFAULT.getSWTFont());
    colorInput(combo);
    return combo;
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createTable(org.eclipse.swt.widgets.Composite, int)
   */
  public Table createTable(Composite parent, int style)
  {
    Table t = new Table(parent, SWT.BORDER | style);
    t.setBackground(de.willuhn.jameica.gui.util.Color.BACKGROUND.getSWTColor());
    t.setForeground(de.willuhn.jameica.gui.util.Color.FOREGROUND.getSWTColor());
    t.setFont(Font.DEFAULT.getSWTFont());
    return t;
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#getName()
   */
  public String getName() {
    return "Default-Look";
  }

  /**
   * @see de.willuhn.jameica.gui.style.StyleFactory#createLabel(org.eclipse.swt.widgets.Composite, int)
   */
  public Label createLabel(Composite parent, int style)
  {
    Label label = new Label(parent,style);
    label.setFont(Font.DEFAULT.getSWTFont());
    return label;
  }

}
