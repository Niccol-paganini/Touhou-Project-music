INSERT INTO characters(id, name, title, description, image_url, audio_url) VALUES
(1, '博丽灵梦', '乐园的巫女', '博丽神社的巫女，负责维护幻想乡结界并解决异变。她性格直率，拥有在空中飞行的能力。', '/media/images/p1.jpg', '/media/audio/m1.wav'),
(2, '雾雨魔理沙', '普通的魔法使', '居住在魔法森林的人类魔法使，喜欢收集魔法道具，擅长光与热系魔法。', '/media/images/p2.jpg', '/media/audio/m2.wav'),
(3, '十六夜咲夜', '完美潇洒的女仆', '红魔馆的女仆长，擅长操纵时间与使用飞刀，负责馆内的日常管理。', '/media/images/p3.jpg', '/media/audio/m3.wav'),
(4, '魂魄妖梦', '半人半灵的庭师', '白玉楼的庭师与剑术指导，使用楼观剑和白楼剑，身边伴有半灵。', '/media/images/p4.jpg', '/media/audio/m4.wav'),
(5, '射命丸文', '传统的幻想记者', '妖怪之山的鸦天狗记者，经营文文。新闻，行动迅速且善于收集消息。', '/media/images/p5.jpg', '/media/audio/m5.wav'),
(6, '东风谷早苗', '被祭祀的风之人', '守矢神社的风祝，能够引发奇迹，从外界来到幻想乡生活。', '/media/images/p6.jpg', '/media/audio/m6.wav'),
(7, '琪露诺', '冰之妖精', '居住在雾之湖附近的妖精，拥有操纵冷气的能力，活泼且自信。', '/media/images/p7.png', '/media/audio/m7.wav')
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    title = VALUES(title),
    description = VALUES(description),
    image_url = VALUES(image_url),
    audio_url = VALUES(audio_url);

