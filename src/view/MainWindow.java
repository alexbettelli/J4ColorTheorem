package view;

import controller.ControllerForView;
import conf.Config;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;

public class MainWindow extends JFrame {

    //---------------------------------------------------------------
    // STATIC CONSTANTS
    //---------------------------------------------------------------
	private static final int PANEL_HEIGHT = 650;
	private static final int PANEL_WEIDTH = 575;
    private static final String GAME_NAME_LABEL = "J4ColorTheorem";
    private static final String START_BUTTON_TEXT = "Start";
    private static final String LEVEL_BUTTON_TEXT = "Select Level";
    private static final String OPTION_BUTTON_TEXT = "Options";
    private static final String INFO_BUTTON_TEXT = "Info";
    private static final String BACK_BUTTON_TEXT = "Back";
    private static final String SOUND_BUTTON_TEXT = "On";
    private static final String SOUND_LABEL = "Sound";
    private static final String SELECT_PALETTE_LABEL = "Select Color Palette";
    private static final String NEXT_LEVEL_BUTTON_TEXT = "Next Level";
    private static final String RESET_BUTTON_TEXT = "Reset";
    private static final String FONT = "Times New Roman";

    //---------------------------------------------------------------
    // INSTANCE ATTRIBUTES
    //---------------------------------------------------------------

    private ButtonGroup buttonGroupPalette;

    private JButton startButton;
    private JButton levelButton;
    private JButton optionsButton;
    private JButton infoButton;
    private JButton backButtonInGame;
    private JButton backButtonInfo;
    private JButton backButtonLevel;
    private JButton backButtonOption;
    private JButton soundButton;
    private JButton level1Button;
    private JButton level2Button;
    private JButton level3Button;
    private JButton level4Button;
    private JButton level5Button;
    private JButton level6Button;
    private JButton level7Button;
    private JButton level8Button;
    private JButton level9Button;
    private JButton level10Button;
    private JButton colorButton1;
    private JButton colorButton2;
    private JButton colorButton3;
    private JButton colorButton4;
    private JButton nextLevelButton;
    private JButton resetButton;

    private JLabel gameLevelLabel;
    private JLabel nameGameLabel;
    private JLabel selectPaletteLabel;
    private JLabel soundLabel;
    private JLabel imgPalette1;
    private JLabel imgPalette2;
    private JLabel imgPalette3;
    private JLabel levelPanelTitle;
    private JLabel backgroundLabel;

    private JPanel menuPanel;
    private JPanel gamePanel;
    private JPanel drawPanel;
    private JPanel levelPanel;
    private JPanel optionPanel;
    private JPanel infoPanel;
    private GameWindow gameWindow;

    private JTextPane infoTextArea;

    private JRadioButton radioButtonPalette1;
    private JRadioButton radioButtonPalette2;
    private JRadioButton radioButtonPalette3;

    private JScrollPane jScrollPane1;

    private int actualLevel;

    public MainWindow(){
        super("J 4 Color Theorem");
        createGui();
    }

    public void createMenuPanel(){
        menuPanel = new JPanel();
        menuPanel.setBackground(new Color(255, 255, 255));
        menuPanel.setPreferredSize(new Dimension(PANEL_WEIDTH, PANEL_HEIGHT));
        menuPanel.setLayout(null);

        nameGameLabel = new JLabel(GAME_NAME_LABEL);
        nameGameLabel.setFont(new Font(FONT, 1, 36)); // NOI18N
        nameGameLabel.setForeground(new Color(255, 255, 255));
        nameGameLabel.setBounds(160, 32, 261, 43);

        backgroundLabel = new JLabel();
        backgroundLabel.setIcon(new ImageIcon((getClass().getResource("/utils/backgroundImage.png"))));
        backgroundLabel.setBounds(0, 0, PANEL_WEIDTH, PANEL_HEIGHT);

        startButton = new JButton(START_BUTTON_TEXT);
        startButton.setFont(new Font(FONT, 0, 24));
        startButton.setBounds(215, 183, 151, 41);
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startButtonActionPerformed(e);
            }
        });

        levelButton = new JButton(LEVEL_BUTTON_TEXT);
        levelButton.setFont(new Font(FONT, 0, 24));
        levelButton.setBounds(215, 284, 151, 41);
        levelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                levelButtonActionPerformed(e);
            }
        });

        optionsButton = new JButton(OPTION_BUTTON_TEXT);
        optionsButton.setFont(new Font(FONT, 0, 24));
        optionsButton.setBounds(215, 385, 151, 41);
        optionsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                optionsButtonActionPerformed(e);
            }
        });

        infoButton = new JButton(INFO_BUTTON_TEXT);
        infoButton.setFont(new Font(FONT, 0, 24));
        infoButton.setBounds(215, 486, 151, 41);
        infoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                infoButtonActionPerformed(e);
            }
        });


        menuPanel.add(nameGameLabel);
        menuPanel.add(startButton);
        menuPanel.add(levelButton);
        menuPanel.add(optionsButton);
        menuPanel.add(infoButton);
        menuPanel.add(backgroundLabel);
        
    }

    public void createLevelPanel(){
        levelPanel = new JPanel();
        levelPanel.setBackground(new Color(255, 255, 255));
        levelPanel.setPreferredSize(new Dimension(PANEL_WEIDTH, PANEL_HEIGHT));

        backButtonLevel = new JButton(BACK_BUTTON_TEXT);
        backButtonLevel.setPreferredSize(new Dimension(90, 45));
        backButtonLevel.setFont(new Font(FONT, 0, 24));
        backButtonLevel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                backButtonLevelActionPerformed(e);
            }
        });

        level1Button = new JButton("LIVELLO 1");
        level1Button.setPreferredSize(new Dimension(81, 31));
        level1Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level1ButtonActionPerformed(e);
            }
        });

        level2Button = new JButton("LIVELLO 2");
        level2Button.setPreferredSize(new Dimension(81, 31));
        level2Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level2ButtonActionPerformed(e);
            }
        });

        level3Button = new JButton("LIVELLO 3");
        level3Button.setPreferredSize(new Dimension(81, 31));
        level3Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level3ButtonActionPerformed(e);
            }
        });

        level4Button = new JButton("LIVELLO 4");
        level4Button.setPreferredSize(new Dimension(81, 31));
        level4Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level4ButtonActionPerformed(e);
            }
        });

        level5Button = new JButton("LIVELLO 5");
        level5Button.setPreferredSize(new Dimension(81, 31));
        level5Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level5ButtonActionPerformed(e);
            }
        });

        level6Button = new JButton("LIVELLO 6");
        level6Button.setPreferredSize(new Dimension(81, 31));
        level6Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level6ButtonActionPerformed(e);
            }
        });

        level7Button = new JButton("LIVELLO 7");
        level7Button.setPreferredSize(new Dimension(81, 31));
        level7Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level7ButtonActionPerformed(e);
            }
        });

        level8Button = new JButton("LIVELLO 8");
        level8Button.setPreferredSize(new Dimension(81, 31));
        level8Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level8ButtonActionPerformed(e);
            }
        });

        level9Button = new JButton("LIVELLO 9");
        level9Button.setPreferredSize(new Dimension(81, 31));
        level9Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level9ButtonActionPerformed(e);
            }
        });

        level10Button = new JButton("LIVELLO 10 ");
        level10Button.setPreferredSize(new Dimension(89, 31));
        level10Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                level10ButtonActionPerformed(e);
            }
        });

        levelPanelTitle = new JLabel("SELEZIONE LIVELLI");
        levelPanelTitle.setFont(new Font(FONT, 0, 26)); // NOI18N
        levelPanelTitle.setForeground(new Color(255, 0, 0));

        //LAYOUT OF LEVELPANEL
        GroupLayout levelPanelLayout = new GroupLayout(levelPanel);
        levelPanel.setLayout(levelPanelLayout);
        levelPanelLayout.setHorizontalGroup(
            levelPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(GroupLayout.Alignment.TRAILING, levelPanelLayout.createSequentialGroup()
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(level10Button, GroupLayout.PREFERRED_SIZE, 105, GroupLayout.PREFERRED_SIZE)
                .addGap(232, 232, 232))
            .addGroup(levelPanelLayout.createSequentialGroup()
                .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(levelPanelLayout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                            .addComponent(level4Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(level7Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(level1Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(89, 89, 89)
                        .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                            .addComponent(level2Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(level8Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(level5Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(89, 89, 89)
                        .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
                            .addComponent(level6Button , GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(level9Button, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(level3Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(backButtonLevel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addGroup(levelPanelLayout.createSequentialGroup()
                        .addGap(175, 175, 175)
                        .addComponent(levelPanelTitle)))
                .addContainerGap(80, Short.MAX_VALUE))
        );
        levelPanelLayout.setVerticalGroup(
            levelPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(levelPanelLayout.createSequentialGroup()
                .addComponent(backButtonLevel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addComponent(levelPanelTitle)
                .addGap(100, 100, 100)
                .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(level1Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(level2Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(level3Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(level4Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(level5Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(level6Button , GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(levelPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(level7Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(level8Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(level9Button, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(44, 44, 44)
                .addComponent(level10Button, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(190, 190, 190))
        );

        levelPanel.setVisible(false);
    }



    public void createOptionPanel(){
        optionPanel = new JPanel();
        optionPanel.setBackground(new Color(255, 255, 255));
        optionPanel.setPreferredSize(new Dimension(PANEL_WEIDTH, PANEL_HEIGHT));

        backButtonOption = new JButton(BACK_BUTTON_TEXT);
        backButtonOption.setFont(new Font(FONT, 0, 24));
        backButtonOption.setPreferredSize(new Dimension(90, 45));

        backButtonOption.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                backButtonOptionActionPerformed(e);
            }
        });

        soundButton = new JButton(SOUND_BUTTON_TEXT);
        soundButton.setFont(new Font(FONT, 0, 24)); // NOI18N
        soundButton.setPreferredSize(new Dimension(90, 51));
        soundButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                soundButtonActionPerformed(e);
            }
        });

        soundLabel = new JLabel(SOUND_LABEL);
        soundLabel.setBackground(new Color(255, 255, 255));
        soundLabel.setFont(new Font(FONT, 0, 20)); // NOI18N

        selectPaletteLabel = new JLabel(SELECT_PALETTE_LABEL);
        selectPaletteLabel.setFont(new Font(FONT, 0, 24)); // NOI18N
        selectPaletteLabel.setForeground(new Color(255, 0, 0));

        radioButtonPalette1 = new JRadioButton("",true);
        radioButtonPalette1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               radioButtonPalette1ActionPerformed(e);
            }
        });
        radioButtonPalette2 = new JRadioButton();
        radioButtonPalette2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                radioButtonPalette2ActionPerformed(e);
            }
        });
        radioButtonPalette3 = new JRadioButton();
        radioButtonPalette3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                radioButtonPalette3ActionPerformed(e);
            }
        });
        buttonGroupPalette = new ButtonGroup();
        buttonGroupPalette.add(radioButtonPalette1);
        buttonGroupPalette.add(radioButtonPalette2);
        buttonGroupPalette.add(radioButtonPalette3);

        imgPalette1 = new JLabel();
        imgPalette1.setPreferredSize(new Dimension(240, 45));
        imgPalette1.setIcon(new ImageIcon((getClass().getResource("/utils/palette1.png")))); // NOI18N


        imgPalette2 = new JLabel();
        imgPalette2.setPreferredSize(new Dimension(240, 45));
        imgPalette2.setIcon(new ImageIcon((getClass().getResource("/utils/palette2.png"))));

        imgPalette3 = new JLabel();
        imgPalette3.setPreferredSize(new Dimension(240, 45));
        imgPalette3.setIcon(new ImageIcon((getClass().getResource("/utils/palette3.png"))));
        

        //LAYOUT OF OPTIONPANEL
        GroupLayout optionPanelLayout = new GroupLayout(optionPanel);
        optionPanel.setLayout(optionPanelLayout);
        optionPanelLayout.setHorizontalGroup(
            optionPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(optionPanelLayout.createSequentialGroup()
                .addComponent(backButtonOption, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(optionPanelLayout.createSequentialGroup()
                .addGroup(optionPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(optionPanelLayout.createSequentialGroup()
                        .addGap(223, 223, 223)
                        .addComponent(selectPaletteLabel))
                    .addGroup(optionPanelLayout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(optionPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(radioButtonPalette2)
                            .addGroup(optionPanelLayout.createSequentialGroup()
                                .addGroup(optionPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(radioButtonPalette1)
                                    .addComponent(radioButtonPalette3))
                                .addGap(128, 128, 128)
                                .addGroup(optionPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(imgPalette3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(imgPalette2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(imgPalette1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(136, Short.MAX_VALUE))
            .addGroup(GroupLayout.Alignment.TRAILING, optionPanelLayout.createSequentialGroup()
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(soundLabel)
                .addGap(108, 108, 108)
                .addComponent(soundButton, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(168, 168, 168))
        );
        optionPanelLayout.setVerticalGroup(
            optionPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(optionPanelLayout.createSequentialGroup()
                .addComponent(backButtonOption, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(102, 102, 102)
                .addGroup(optionPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(soundButton, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(soundLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(selectPaletteLabel)
                .addGap(89, 89, 89)
                .addGroup(optionPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addGroup(optionPanelLayout.createSequentialGroup()
                        .addComponent(radioButtonPalette1)
                        .addGap(60, 60, 60)
                        .addComponent(radioButtonPalette2)
                        .addGap(60, 60, 60)
                        .addComponent(radioButtonPalette3)
                        .addGap(72, 72, 72))
                    .addGroup(optionPanelLayout.createSequentialGroup()
                        .addComponent(imgPalette1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(imgPalette2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addComponent(imgPalette3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addGap(62, 62, 62))))
        );

        optionPanel.setVisible(false);
    }

    public void createInfoPanel(){
        infoPanel = new JPanel();
        infoPanel.setBackground(new Color(255, 255, 255));
        infoPanel.setPreferredSize(new Dimension(PANEL_WEIDTH, PANEL_HEIGHT));

        backButtonInfo = new JButton(BACK_BUTTON_TEXT);
        backButtonInfo.setPreferredSize(new Dimension(90, 45));
        backButtonInfo.setFont(new Font(FONT, 0, 24)); // NOI18N
        backButtonInfo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                backButtonInfoActionPerformed(e);
            }
        });

        infoTextArea = new JTextPane();
        infoTextArea.setFont(new Font(FONT, 0, 17)); // NOI18N
        infoTextArea.setText(Config.getInstance().getJTextPaneText());
        infoTextArea.setEditable(false);
        jScrollPane1 = new JScrollPane();
        jScrollPane1.setViewportView(infoTextArea);

        //LAYOUT OF INFOPANEL
        GroupLayout infoPanelLayout = new GroupLayout(infoPanel);
        infoPanel.setLayout(infoPanelLayout);
        infoPanelLayout.setHorizontalGroup(
            infoPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(infoPanelLayout.createSequentialGroup()
                .addComponent(backButtonInfo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 485, Short.MAX_VALUE))
            .addGroup(infoPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(GroupLayout.Alignment.TRAILING, infoPanelLayout.createSequentialGroup()
                    .addContainerGap(177, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 235, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(163, Short.MAX_VALUE)))
        );
        infoPanelLayout.setVerticalGroup(
            infoPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(infoPanelLayout.createSequentialGroup()
                .addComponent(backButtonInfo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(infoPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(GroupLayout.Alignment.TRAILING, infoPanelLayout.createSequentialGroup()
                    .addContainerGap(118, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 332, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(200, Short.MAX_VALUE)))
        );

        infoPanel.setVisible(false);
    }

    public void createGamePanel(){
        gamePanel = new JPanel();
        gamePanel.setBackground(new Color(255, 255, 255));
        gamePanel.setPreferredSize(new Dimension(PANEL_WEIDTH, PANEL_HEIGHT));

        drawPanel = new JPanel();
        drawPanel.setBackground(new Color(204, 204, 204));
        drawPanel.setPreferredSize(new Dimension(500,450));

        backButtonInGame = new JButton(BACK_BUTTON_TEXT);
        backButtonInGame.setPreferredSize(new Dimension(90, 45));
        backButtonInGame.setFont(new Font(FONT, 0, 24));
        backButtonInGame.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                backButtonInGameActionPerformed(e);
            }
        });

        gameLevelLabel = new JLabel("Livello 1");
        gameLevelLabel.setFont(new Font(FONT, 0, 20)); // NOI18N
        gameLevelLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        nextLevelButton = new JButton(NEXT_LEVEL_BUTTON_TEXT);
        nextLevelButton.setFont(new Font(FONT, 0, 24)); // NOI18N
        nextLevelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nextLevelButtonActionPerformed(e);
            }
        });
        resetButton = new JButton(RESET_BUTTON_TEXT);  
        resetButton.setFont(new Font(FONT, 0, 24));      
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetButtonActionPerformed(e);
            }
        });

        colorButton1 = new JButton();
        colorButton1.setPreferredSize(new Dimension(33, 33));
        colorButton1.setBackground(ColorSetting.getInstance().getColor(0));
        colorButton1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                colorButton1ActionPerformed(e);
            }
        });

        colorButton2 = new JButton();
        colorButton2.setPreferredSize(new Dimension(33, 33));
        colorButton2.setBackground(ColorSetting.getInstance().getColor(1));
        colorButton2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                colorButton2ActionPerformed(e);
            }
        });

        colorButton3 = new JButton();
        colorButton3.setPreferredSize(new Dimension(33, 33));
        colorButton3.setBackground(ColorSetting.getInstance().getColor(2));
        colorButton3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                colorButton3ActionPerformed(e);
            }
        });

        colorButton4 = new JButton();
        colorButton4.setPreferredSize(new Dimension(33, 33));
        colorButton4.setBackground(ColorSetting.getInstance().getColor(3));
        colorButton4.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e){
                colorButton4ActionPerformed(e);
            }
        });

        this.gameWindow = new GameWindow(nextLevelButton);
        this.gamePanel.add(gameWindow);
        this.gameWindow.setBounds(90,120,402,402);//(100,100,402,402)



        //LAYOUT OF GAMEPANEL
        GroupLayout gamePanelLayout = new GroupLayout(gamePanel);
        gamePanel.setLayout(gamePanelLayout);
        gamePanelLayout.setHorizontalGroup(
            gamePanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(gamePanelLayout.createSequentialGroup()
                .addComponent(backButtonInGame, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(gamePanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(gameLevelLabel, GroupLayout.PREFERRED_SIZE, 89, GroupLayout.PREFERRED_SIZE)
                    .addComponent(resetButton, GroupLayout.PREFERRED_SIZE, 89, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(nextLevelButton))
            .addGroup(GroupLayout.Alignment.TRAILING, gamePanelLayout.createSequentialGroup()
                .addContainerGap(109, Short.MAX_VALUE)
                .addComponent(colorButton1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75)
                .addComponent(colorButton2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75)
                .addComponent(colorButton3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75)
                .addComponent(colorButton4, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(109, 109, 109))
            .addGroup(GroupLayout.Alignment.TRAILING, gamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(drawPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        gamePanelLayout.setVerticalGroup(
            gamePanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(gamePanelLayout.createSequentialGroup()
                .addGroup(gamePanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
                    .addGroup(gamePanelLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(gameLevelLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(backButtonInGame, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nextLevelButton, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0)
                .addComponent(resetButton, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(drawPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(gamePanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(colorButton1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(colorButton2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(colorButton3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(colorButton4, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        gamePanel.setVisible(false);
    }

    public void createGui(){
    	this.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        this.createMenuPanel();
        this.createLevelPanel();
        this.createOptionPanel();
        this.createInfoPanel();
        this.createGamePanel();

        //  LAYOUT OF MAINGUI
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(levelPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(optionPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(menuPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(infoPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(gamePanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(levelPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(infoPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(menuPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(gamePanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(optionPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pack();
    }

    //----------------------------------------------
    // PRIVATE METHOD
    //----------------------------------------------

    private void loadSelectedLevel(ActionEvent e, int numlvl) {
        gameWindow.loadLevel(numlvl);
        repaint();
        levelPanel.setVisible(false);
        gamePanel.setVisible(true);
        menuPanel.setVisible(false);
    }

    //-------------------------------------------------------
    // IMPLEMENTS OF BUTTONS ACTIONPERFORMED
    //-------------------------------------------------------

    private void startButtonActionPerformed(ActionEvent e) {
        gameWindow.loadLevel(actualLevel);
        repaint();
        gamePanel.setVisible(true);
        menuPanel.setVisible(false);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void levelButtonActionPerformed(ActionEvent e) {
        levelPanel.setVisible(true);
        menuPanel.setVisible(false);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void optionsButtonActionPerformed(ActionEvent e) {
        optionPanel.setVisible(true);
        menuPanel.setVisible(false);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void infoButtonActionPerformed(ActionEvent e) {
        infoPanel.setVisible(true);
        menuPanel.setVisible(false);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void backButtonInGameActionPerformed(ActionEvent e) {
        gamePanel.setVisible(false);
        menuPanel.setVisible(true);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void backButtonLevelActionPerformed(ActionEvent e) {
        levelPanel.setVisible(false);
        menuPanel.setVisible(true);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void backButtonOptionActionPerformed(ActionEvent e) {
        optionPanel.setVisible(false);
        menuPanel.setVisible(true);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void backButtonInfoActionPerformed(ActionEvent e) {
        infoPanel.setVisible(false);
        menuPanel.setVisible(true);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level1ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,0);
        actualLevel=0;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level2ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,1);
        actualLevel=1;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level3ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,2);
        actualLevel=2;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level4ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,3);
        actualLevel=3;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level5ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,4);
        actualLevel=4;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level6ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,5);
        actualLevel=5;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level7ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,6);
        actualLevel=6;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level8ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,7);
        actualLevel=7;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level9ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,8);
        actualLevel=8;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void level10ButtonActionPerformed(ActionEvent e){
        loadSelectedLevel(e,9);
        actualLevel=9;
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
        private void soundButtonActionPerformed(ActionEvent e) {
        if (ControllerForView.getInstance().getStatusOfSound()){
            soundButton.setText("Off");
            ControllerForView.getInstance().setSoundOff();
            ControllerForView.getInstance().playClickEffect();
        }else {
            soundButton.setText("On");
            ControllerForView.getInstance().setSoundOn();
        }
    }
    private void radioButtonPalette1ActionPerformed(ActionEvent e) {
        ColorSetting.getInstance().setSelectedPalette(0);
        colorButton1.setBackground(ColorSetting.getInstance().getColor(0));
        colorButton2.setBackground(ColorSetting.getInstance().getColor(1));
        colorButton3.setBackground(ColorSetting.getInstance().getColor(2));
        colorButton4.setBackground(ColorSetting.getInstance().getColor(3));
        ColorSetting.getInstance().setSelectedPalette(0);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void radioButtonPalette2ActionPerformed(ActionEvent e) {
        ColorSetting.getInstance().setSelectedPalette(1);
        colorButton1.setBackground(ColorSetting.getInstance().getColor(0));
        colorButton2.setBackground(ColorSetting.getInstance().getColor(1));
        colorButton3.setBackground(ColorSetting.getInstance().getColor(2));
        colorButton4.setBackground(ColorSetting.getInstance().getColor(3));
        ColorSetting.getInstance().setSelectedPalette(1);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void radioButtonPalette3ActionPerformed(ActionEvent e) {
        ColorSetting.getInstance().setSelectedPalette(2);
        colorButton1.setBackground(ColorSetting.getInstance().getColor(0));
        colorButton2.setBackground(ColorSetting.getInstance().getColor(1));
        colorButton3.setBackground(ColorSetting.getInstance().getColor(2));
        colorButton4.setBackground(ColorSetting.getInstance().getColor(3));
        ColorSetting.getInstance().setSelectedPalette(2);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void colorButton1ActionPerformed(ActionEvent e){
        if (ControllerForView.getInstance().getStatusOfSound()){
            ControllerForView.getInstance().playClickEffect();}
        ColorSetting.getInstance().setSelectedColor(0);
    }
    private void colorButton2ActionPerformed(ActionEvent e){
        if (ControllerForView.getInstance().getStatusOfSound()){
            ControllerForView.getInstance().playClickEffect();}
        ColorSetting.getInstance().setSelectedColor(1);
    }
    private void colorButton3ActionPerformed(ActionEvent e){
        if (ControllerForView.getInstance().getStatusOfSound()){
            ControllerForView.getInstance().playClickEffect();}
        ColorSetting.getInstance().setSelectedColor(2);
    }
    private void colorButton4ActionPerformed(ActionEvent e){
        if (ControllerForView.getInstance().getStatusOfSound()){
            ControllerForView.getInstance().playClickEffect();}
        ColorSetting.getInstance().setSelectedColor(3);
    }

    public void resetButtonActionPerformed(ActionEvent e){
        gameWindow.resetBoard();
        nextLevelButton.setEnabled(false);
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }
    private void nextLevelButtonActionPerformed(ActionEvent e){
        actualLevel++;
        gameWindow.loadLevel(actualLevel);
        gameWindow.setMouseClickedFalse();
        gameLevelLabel.setText("Livello "+(actualLevel+1));
        nextLevelButton.setEnabled(false);
        repaint();
        if (ControllerForView.getInstance().getStatusOfSound())
            ControllerForView.getInstance().playClickEffect();
    }

    /*@Override
    public void actionPerformed(ActionEvent e) {
        //do nothing
    }*/



}
