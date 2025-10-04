import java.awt.GridBagConstraints
import java.awt.GridBagLayout
import java.awt.Insets
import java.awt.event.ActionEvent
import java.awt.event.ActionListener
import javax.swing.*

class TFCRodrigo : JFrame() {
    private val pastaField: JTextField
    private val modeloComboBox: JComboBox<String?>
    private val infoTextArea: JTextArea

    init {
        try {
            // Look & Feel do sistema operativo
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName())
        } catch (e: Exception) {
            println("Não foi possível aplicar o look & feel do sistema.")
        }

        setTitle("TFC do Rodrigo")
        setDefaultCloseOperation(EXIT_ON_CLOSE)
        setSize(600, 400)
        setLocationRelativeTo(null) // Centra a janela

        // Painel principal com GridBagLayout
        val painel = JPanel(GridBagLayout())
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10))
        val gbc = GridBagConstraints()
        gbc.insets = Insets(5, 5, 5, 5)
        gbc.anchor = GridBagConstraints.WEST
        gbc.fill = GridBagConstraints.HORIZONTAL

        // --- Linha 1: Label "Pasta" ---
        gbc.gridx = 0
        gbc.gridy = 0
        painel.add(JLabel("Pasta:"), gbc)

        pastaField = JTextField()
        pastaField.setEditable(false)
        gbc.gridx = 1
        gbc.weightx = 1.0
        painel.add(pastaField, gbc)

        val selecionarPastaButton = JButton("Selecionar Pasta")
        gbc.gridx = 2
        gbc.weightx = 0.0
        gbc.fill = GridBagConstraints.NONE // Evita esticar o botão
        painel.add(selecionarPastaButton, gbc)
        selecionarPastaButton.addActionListener(ActionListener { e: ActionEvent? -> selecionarPasta() })

        // Reset fill para o resto
        gbc.fill = GridBagConstraints.HORIZONTAL

        // --- Linha 2: Modelo ---
        gbc.gridx = 0
        gbc.gridy = 1
        painel.add(JLabel("Modelo:"), gbc)

        modeloComboBox = JComboBox<String?>(arrayOf<String>("Modelo A", "Modelo B", "Modelo C"))
        gbc.gridx = 1
        gbc.gridwidth = 2
        painel.add(modeloComboBox, gbc)
        gbc.gridwidth = 1

        // --- Linha 3: Informações ---
        gbc.gridx = 0
        gbc.gridy = 2
        gbc.anchor = GridBagConstraints.NORTHWEST
        painel.add(JLabel("Informações:"), gbc)

        infoTextArea = JTextArea(10, 40)
        infoTextArea.setEditable(false)
        infoTextArea.setLineWrap(true)
        infoTextArea.setWrapStyleWord(true)
        val scrollPane = JScrollPane(infoTextArea)

        gbc.gridx = 1
        gbc.gridy = 2
        gbc.gridwidth = 2
        gbc.weighty = 1.0
        gbc.fill = GridBagConstraints.BOTH
        painel.add(scrollPane, gbc)
        gbc.gridwidth = 1
        gbc.weighty = 0.0
        gbc.fill = GridBagConstraints.HORIZONTAL

        // --- Linha 4: Botão Enviar alinhado à direita ---
        val enviarButton = JButton("Enviar Dados")
        gbc.gridx = 2
        gbc.gridy = 3
        gbc.anchor = GridBagConstraints.SOUTHEAST
        gbc.fill = GridBagConstraints.NONE
        painel.add(enviarButton, gbc)
        enviarButton.addActionListener(ActionListener { e: ActionEvent? -> enviarDados() })

        add(painel)
        setVisible(true)
    }

    private fun selecionarPasta() {
        val seletor = JFileChooser()
        seletor.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY)
        val resultado = seletor.showOpenDialog(this)
        if (resultado == JFileChooser.APPROVE_OPTION) {
            val pasta = seletor.getSelectedFile()
            pastaField.setText(pasta.getAbsolutePath())
            infoTextArea.append("Pasta selecionada: " + pasta.getAbsolutePath() + "\n")
        }
    }

    private fun enviarDados() {
        val pasta = pastaField.getText()
        val modelo = modeloComboBox.getSelectedItem() as String?
        infoTextArea.append("A enviar dados...\n")
        infoTextArea.append("Pasta: " + pasta + "\n")
        infoTextArea.append("Modelo: " + modelo + "\n")
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            SwingUtilities.invokeLater(Runnable { TFCRodrigo() })
        }
    }
}
