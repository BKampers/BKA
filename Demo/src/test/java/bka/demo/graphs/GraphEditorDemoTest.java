/*
** © Bart Kampers
*/

package bka.demo.graphs;

import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import static org.junit.Assert.*;
import org.junit.*;


public class GraphEditorDemoTest {

    @Test
    public void testOnlyOneSelectorButtonStaysSelected() {
        JToggleButton first = new JToggleButton();
        JToggleButton second = new JToggleButton();
        Set<JToggleButton> buttons = Set.of(first, second);
        first.addItemListener(event -> GraphEditorDemo.keepSingleSelection(event, first, buttons));
        second.addItemListener(event -> GraphEditorDemo.keepSingleSelection(event, second, buttons));
        first.setSelected(true);
        second.setSelected(true);
        assertFalse(first.isSelected());
        assertTrue(second.isSelected());
        second.setSelected(false);
        assertFalse(first.isSelected());
        assertFalse(second.isSelected());
    }

}
