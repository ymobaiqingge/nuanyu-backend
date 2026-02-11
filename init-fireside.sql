-- 使用 nuanyu 数据库
USE nuanyu;

-- 围炉话 - 话题表
CREATE TABLE IF NOT EXISTS topic (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '话题ID',
    title VARCHAR(200) NOT NULL COMMENT '标题',
    content TEXT COMMENT '内容',
    author_id BIGINT NOT NULL COMMENT '作者ID',
    author_name VARCHAR(50) COMMENT '作者昵称',
    tag VARCHAR(20) DEFAULT '闲聊' COMMENT '标签：生活/心情/读书/树洞/闲聊',
    replies_count INT DEFAULT 0 COMMENT '回复数',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-正常 1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_tag (tag),
    INDEX idx_time (create_time),
    INDEX idx_deleted (deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='围炉话题表';

-- 围炉话 - 回复表（一层回复）
CREATE TABLE IF NOT EXISTS reply (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '回复ID',
    topic_id BIGINT NOT NULL COMMENT '话题ID',
    author_id BIGINT NOT NULL COMMENT '作者ID',
    author_name VARCHAR(50) COMMENT '作者昵称',
    content TEXT NOT NULL COMMENT '回复内容',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-正常 1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_topic (topic_id),
    INDEX idx_time (create_time),
    INDEX idx_deleted (deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='围炉回复表';

-- 插入一些示例数据
INSERT INTO topic (title, content, author_id, author_name, tag, replies_count) VALUES
('这个冬天，你最想学会的一道菜', '我想学会炖一锅好汤，让屋子里都是暖暖的香味。慢火细炖，不着急，等肉烂等汤浓...', 1, '围炉小火', '生活', 24),
('分享一个最近让你感到平静的时刻', '昨天傍晚，看着窗外的云慢慢变色，突然觉得什么都不用着急...', 1, '午后阳光', '心情', 47),
('你有多久没有好好读完一本书了？', '不着急，unread的书也是一种风景。有些书，本来就不必急着读完...', 1, '慢慢读', '读书', 32),
('如果可以给十年前的自己写封信', '我想告诉她，那些着急的事，后来都不重要了...', 1, '时光邮差', '树洞', 56);
