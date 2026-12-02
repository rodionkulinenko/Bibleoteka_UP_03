-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Хост: 127.0.0.1
-- Время создания: Ноя 28 2026 г., 08:01
-- Версия сервера: 10.4.32-MariaDB
-- Версия PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- База данных: `library`
--

-- --------------------------------------------------------

--
-- Структура таблицы `author`
--

CREATE TABLE `author` (
  `id_author` int(11) NOT NULL,
  `name` varchar(30) NOT NULL,
  `fam` varchar(30) NOT NULL,
  `otchestvo` varchar(30) NOT NULL,
  `date_birth` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `author`
--

INSERT INTO `author` (`id_author`, `name`, `fam`, `otchestvo`, `date_birth`) VALUES
(1, 'Михаил', 'Булгаков', 'Афанасьевич', '1891-05-15'),
(2, 'Федор', 'Достоевский', 'Михайлович', '1821-11-11'),
(3, 'Лев', 'Толстой', 'Николаевич', '1828-09-09'),
(4, 'Александр', 'Пушкин', 'Сергеевич', '1799-06-06'),
(5, 'Михаил', 'Шолохов', 'Александрович', '1905-05-24'),
(6, 'Михаил', 'Лермонтов', 'Юрьевич', '1814-10-15'),
(7, 'Иван', 'Тургенев', 'Сергеевич', '1818-11-09'),
(8, 'Николай', 'Гоголь', 'Васильевич', '1809-04-01'),
(9, 'Антон', 'Чехов', 'Павлович', '1860-01-29'),
(10, 'Брюс', 'Эккель', 'Роберт', '1957-07-08');

-- --------------------------------------------------------

--
-- Структура таблицы `authorship`
--

CREATE TABLE `authorship` (
  `id_authorship` int(11) NOT NULL,
  `id_book` int(11) NOT NULL,
  `id_author` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `authorship`
--

INSERT INTO `authorship` (`id_authorship`, `id_book`, `id_author`) VALUES
(1, 1, 1),
(2, 2, 2),
(3, 3, 3),
(4, 4, 4),
(5, 5, 5),
(6, 6, 6),
(7, 7, 7),
(8, 8, 8),
(9, 9, 9),
(10, 10, 10);

-- --------------------------------------------------------

--
-- Структура таблицы `book`
--

CREATE TABLE `book` (
  `id_book` int(11) NOT NULL,
  `condition_book` varchar(50) NOT NULL,
  `rack` varchar(30) NOT NULL,
  `pub_year` int(4) NOT NULL,
  `title` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `book`
--

INSERT INTO `book` (`id_book`, `condition_book`, `rack`, `pub_year`, `title`) VALUES
(1, 'Отличное', 'Стеллаж А-1', 2019, 'Мастер и Маргарита'),
(2, 'Хорошее', 'Стеллаж А-2', 2020, 'Преступление и наказание'),
(3, 'Удовлетворительное', 'Стеллаж Б-1', 2018, 'Война и мир'),
(4, 'Отличное', 'Стеллаж А-3', 2021, 'Евгений Онегин'),
(5, 'Хорошее', 'Стеллаж Б-2', 2017, 'Тихий Дон'),
(6, 'Отличное', 'Стеллаж В-1', 2022, 'Герой нашего времени'),
(7, 'Хорошее', 'Стеллаж В-2', 2020, 'Отцы и дети'),
(8, 'Удовлетворительное', 'Стеллаж Г-1', 2019, 'Мертвые души'),
(9, 'Отличное', 'Стеллаж Г-2', 2021, 'Вишневый сад'),
(10, 'Новое', 'Стеллаж Д-1', 2023, 'Философия Java');

-- --------------------------------------------------------

--
-- Структура таблицы `books`
--

CREATE TABLE `books` (
  `id` int(11) NOT NULL,
  `title` varchar(200) NOT NULL,
  `author` varchar(100) NOT NULL,
  `isbn` varchar(20) DEFAULT NULL,
  `publisher` varchar(100) DEFAULT NULL,
  `year_published` int(11) DEFAULT NULL,
  `total_copies` int(11) DEFAULT 1,
  `available_copies` int(11) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `books`
--

INSERT INTO `books` (`id`, `title`, `author`, `isbn`, `publisher`, `year_published`, `total_copies`, `available_copies`) VALUES
(1, 'Война и мир', 'Лев Толстой', '978-5-17-098765-4', 'АСТ', 2015, 5, 3),
(2, 'Преступление и наказание', 'Фёдор Достоевский', '978-5-04-112345-6', 'Эксмо', 2018, 4, 4),
(3, 'Мастер и Маргарита', 'Михаил Булгаков', '978-5-389-12345-7', 'Азбука', 2020, 6, 5),
(4, 'Анна Каренина', 'Лев Толстой', '978-5-17-087654-3', 'АСТ', 2017, 3, 2);

-- --------------------------------------------------------

--
-- Структура таблицы `books_loans`
--

CREATE TABLE `books_loans` (
  `id` int(11) NOT NULL,
  `reader_id` int(11) NOT NULL,
  `book_id` int(11) NOT NULL,
  `librarian_id` int(11) NOT NULL,
  `loan_date` date NOT NULL DEFAULT curdate(),
  `due_date` date NOT NULL,
  `return_date` date DEFAULT NULL,
  `status` varchar(20) DEFAULT 'active'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `books_loans`
--

INSERT INTO `books_loans` (`id`, `reader_id`, `book_id`, `librarian_id`, `loan_date`, `due_date`, `return_date`, `status`) VALUES
(1, 1, 1, 1, '2024-01-15', '2024-02-15', NULL, 'active'),
(2, 2, 3, 2, '2024-01-20', '2024-02-20', '2024-02-18', 'returned'),
(3, 3, 2, 1, '2024-02-01', '2024-03-01', NULL, 'active'),
(4, 1, 4, 3, '2024-02-10', '2024-03-10', '2024-03-05', 'returned');

-- --------------------------------------------------------

--
-- Структура таблицы `issuance`
--

CREATE TABLE `issuance` (
  `id_issuance` int(11) NOT NULL,
  `id_book` int(11) NOT NULL,
  `id_sotr` int(11) NOT NULL,
  `id_reader` int(11) NOT NULL,
  `date_issue` date NOT NULL,
  `date_return` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `issuance`
--

INSERT INTO `issuance` (`id_issuance`, `id_book`, `id_sotr`, `id_reader`, `date_issue`, `date_return`) VALUES
(501, 1, 11, 101, '2025-09-01', '2025-09-15'),
(502, 2, 12, 102, '2025-09-02', '2025-09-16'),
(503, 10, 13, 103, '2025-09-03', '2025-09-17'),
(504, 4, 14, 104, '2025-09-04', '2025-09-18'),
(505, 5, 15, 105, '2025-09-05', '2025-09-19'),
(506, 6, 16, 106, '2025-09-06', '2025-09-20'),
(507, 7, 17, 107, '2025-09-07', '2025-09-21'),
(508, 8, 18, 108, '2025-09-08', '2025-09-22'),
(509, 9, 19, 109, '2025-09-09', '2025-09-23'),
(510, 3, 20, 110, '2025-09-10', '2025-09-24');

-- --------------------------------------------------------

--
-- Структура таблицы `librarians`
--

CREATE TABLE `librarians` (
  `id` int(11) NOT NULL,
  `last_name` varchar(100) NOT NULL,
  `first_name` varchar(100) NOT NULL,
  `position` varchar(100) DEFAULT NULL,
  `hire_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `librarians`
--

INSERT INTO `librarians` (`id`, `last_name`, `first_name`, `position`, `hire_date`) VALUES
(1, 'Смирнова', 'Ольга', 'Старший библиотекарь', '2015-03-01'),
(2, 'Волков', 'Дмитрий', 'Библиотекарь', '2018-07-15'),
(3, 'Морозова', 'Анна', 'Библиотекарь', '2020-11-20');

-- --------------------------------------------------------

--
-- Структура таблицы `reader`
--

CREATE TABLE `reader` (
  `id_reader` int(11) NOT NULL,
  `fam` varchar(30) NOT NULL,
  `name` varchar(30) NOT NULL,
  `otchestvo` varchar(30) NOT NULL,
  `telefon` varchar(17) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `reader`
--

INSERT INTO `reader` (`id_reader`, `fam`, `name`, `otchestvo`, `telefon`) VALUES
(101, 'Александров', 'Игорь', 'Петрович', '89184501122'),
(102, 'Белова', 'Ирина', 'Николаевна', '89183402211'),
(103, 'Громов', 'Сергей', 'Александрович', '89281112233'),
(104, 'Дроздова', 'Екатерина', 'Владимировна', '89054445566'),
(105, 'Егоров', 'Павел', 'Сергеевич', '89187778899'),
(106, 'Жукова', 'Светлана', 'Игоревна', '89612223344'),
(107, 'Зайцев', 'Никита', 'Максимович', '89505556677'),
(108, 'Карпова', 'Юлия', 'Андреевна', '89098889900'),
(109, 'Лебедев', 'Роман', 'Викторович', '89283334455'),
(110, 'Макарова', 'Дарья', 'Олеговна', '89186667788');

-- --------------------------------------------------------

--
-- Структура таблицы `readers`
--

CREATE TABLE `readers` (
  `id` int(11) NOT NULL,
  `last_name` varchar(100) NOT NULL,
  `first_name` varchar(100) NOT NULL,
  `surname` varchar(100) DEFAULT NULL,
  `birthday` date DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `registration_date` date DEFAULT curdate(),
  `is_active` varchar(20) DEFAULT 'active'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `readers`
--

INSERT INTO `readers` (`id`, `last_name`, `first_name`, `surname`, `birthday`, `phone`, `email`, `registration_date`, `is_active`) VALUES
(1, 'Иванов', 'Иван', 'Иванович', '1990-05-15', '+79161234567', 'ivanov@email.com', '2023-01-10', 'active'),
(2, 'Петрова', 'Елена', 'Сергеевна', '1985-08-22', '+79162345678', 'petrova@email.com', '2023-02-15', 'active'),
(3, 'Сидоров', 'Алексей', 'Владимирович', '1995-12-03', '+79163456789', 'sidorov@email.com', '2023-03-20', 'active'),
(4, 'Кузнецова', 'Мария', 'Андреевна', '1988-04-18', '+79164567890', 'kuznetsova@email.com', '2023-04-05', 'blocked');

-- --------------------------------------------------------

--
-- Структура таблицы `sotr`
--

CREATE TABLE `sotr` (
  `id_sotr` int(11) NOT NULL,
  `fam` varchar(30) NOT NULL,
  `name` varchar(30) NOT NULL,
  `otchestvo` varchar(30) NOT NULL,
  `telefon` varchar(17) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `sotr`
--

INSERT INTO `sotr` (`id_sotr`, `fam`, `name`, `otchestvo`, `telefon`) VALUES
(11, 'Иванова', 'Елена', 'Сергеевна', '89031112233'),
(12, 'Петров', 'Алексей', 'Иванович', '89032223344'),
(13, 'Смирнова', 'Ольга', 'Викторовна', '89033334455'),
(14, 'Кузнецова', 'Анна', 'Дмитриевна', '89034445566'),
(15, 'Соколов', 'Михаил', 'Андреевич', '89035556677'),
(16, 'Морозова', 'Татьяна', 'Николаевна', '89036667788'),
(17, 'Волкова', 'Мария', 'Павловна', '89037778899'),
(18, 'Новиков', 'Дмитрий', 'Олегович', '89038889900'),
(19, 'Федорова', 'Наталья', 'Юрьевна', '89039990011'),
(20, 'Козлов', 'Артем', 'Евгеньевич', '89030001122');

--
-- Индексы сохранённых таблиц
--

--
-- Индексы таблицы `author`
--
ALTER TABLE `author`
  ADD PRIMARY KEY (`id_author`);

--
-- Индексы таблицы `authorship`
--
ALTER TABLE `authorship`
  ADD PRIMARY KEY (`id_authorship`),
  ADD KEY `id_book` (`id_book`),
  ADD KEY `id_author` (`id_author`);

--
-- Индексы таблицы `book`
--
ALTER TABLE `book`
  ADD PRIMARY KEY (`id_book`);

--
-- Индексы таблицы `books`
--
ALTER TABLE `books`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `isbn` (`isbn`);

--
-- Индексы таблицы `books_loans`
--
ALTER TABLE `books_loans`
  ADD PRIMARY KEY (`id`),
  ADD KEY `reader_id` (`reader_id`),
  ADD KEY `book_id` (`book_id`),
  ADD KEY `librarian_id` (`librarian_id`);

--
-- Индексы таблицы `issuance`
--
ALTER TABLE `issuance`
  ADD PRIMARY KEY (`id_issuance`),
  ADD KEY `id_book` (`id_book`),
  ADD KEY `id_sotr` (`id_sotr`),
  ADD KEY `id_reader` (`id_reader`);

--
-- Индексы таблицы `librarians`
--
ALTER TABLE `librarians`
  ADD PRIMARY KEY (`id`);

--
-- Индексы таблицы `reader`
--
ALTER TABLE `reader`
  ADD PRIMARY KEY (`id_reader`);

--
-- Индексы таблицы `readers`
--
ALTER TABLE `readers`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Индексы таблицы `sotr`
--
ALTER TABLE `sotr`
  ADD PRIMARY KEY (`id_sotr`);

--
-- AUTO_INCREMENT для сохранённых таблиц
--

--
-- AUTO_INCREMENT для таблицы `books`
--
ALTER TABLE `books`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT для таблицы `books_loans`
--
ALTER TABLE `books_loans`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT для таблицы `librarians`
--
ALTER TABLE `librarians`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT для таблицы `readers`
--
ALTER TABLE `readers`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Ограничения внешнего ключа сохраненных таблиц
--

--
-- Ограничения внешнего ключа таблицы `authorship`
--
ALTER TABLE `authorship`
  ADD CONSTRAINT `authorship_ibfk_1` FOREIGN KEY (`id_book`) REFERENCES `book` (`id_book`),
  ADD CONSTRAINT `authorship_ibfk_2` FOREIGN KEY (`id_author`) REFERENCES `author` (`id_author`);

--
-- Ограничения внешнего ключа таблицы `books_loans`
--
ALTER TABLE `books_loans`
  ADD CONSTRAINT `books_loans_ibfk_1` FOREIGN KEY (`reader_id`) REFERENCES `readers` (`id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `books_loans_ibfk_2` FOREIGN KEY (`book_id`) REFERENCES `books` (`id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `books_loans_ibfk_3` FOREIGN KEY (`librarian_id`) REFERENCES `librarians` (`id`) ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `issuance`
--
ALTER TABLE `issuance`
  ADD CONSTRAINT `issuance_ibfk_1` FOREIGN KEY (`id_book`) REFERENCES `book` (`id_book`),
  ADD CONSTRAINT `issuance_ibfk_2` FOREIGN KEY (`id_sotr`) REFERENCES `sotr` (`id_sotr`),
  ADD CONSTRAINT `issuance_ibfk_3` FOREIGN KEY (`id_reader`) REFERENCES `reader` (`id_reader`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
