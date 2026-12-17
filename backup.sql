--
-- PostgreSQL database dump
--

\restrict Mwmh6O24Q0RYKsQkZmdSVGD9SFcdzJA8kq7J2RS3RPdbutkBd4QCjgZOxcQxfdU

-- Dumped from database version 17.12 (Debian 17.12-1.pgdg13+1)
-- Dumped by pg_dump version 17.12 (Debian 17.12-1.pgdg13+1)

BEGIN;

DROP SCHEMA IF EXISTS public CASCADE;

CREATE SCHEMA public;

GRANT ALL ON SCHEMA public TO focusflow;
GRANT ALL ON SCHEMA public TO public;

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: goal_categories; Type: TABLE; Schema: public; Owner: focusflow
--

CREATE TABLE public.goal_categories (
    id bigint NOT NULL,
    name character varying(50) NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.goal_categories OWNER TO focusflow;

--
-- Name: goal_categories_id_seq; Type: SEQUENCE; Schema: public; Owner: focusflow
--

CREATE SEQUENCE public.goal_categories_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.goal_categories_id_seq OWNER TO focusflow;

--
-- Name: goal_categories_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: focusflow
--

ALTER SEQUENCE public.goal_categories_id_seq OWNED BY public.goal_categories.id;


--
-- Name: goals; Type: TABLE; Schema: public; Owner: focusflow
--

CREATE TABLE public.goals (
    id bigint NOT NULL,
    title character varying(255) NOT NULL,
    priority integer NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    category_id bigint NOT NULL
);


ALTER TABLE public.goals OWNER TO focusflow;

--
-- Name: goals_id_seq; Type: SEQUENCE; Schema: public; Owner: focusflow
--

CREATE SEQUENCE public.goals_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.goals_id_seq OWNER TO focusflow;

--
-- Name: goals_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: focusflow
--

ALTER SEQUENCE public.goals_id_seq OWNED BY public.goals.id;


--
-- Name: milestones; Type: TABLE; Schema: public; Owner: focusflow
--

CREATE TABLE public.milestones (
    id bigint NOT NULL,
    goal_id bigint NOT NULL,
    title character varying(100) NOT NULL,
    weight integer NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    completed boolean DEFAULT false NOT NULL,
    CONSTRAINT chk_milestones_weight CHECK (((weight >= 1) AND (weight <= 100)))
);


ALTER TABLE public.milestones OWNER TO focusflow;

--
-- Name: milestones_id_seq; Type: SEQUENCE; Schema: public; Owner: focusflow
--

CREATE SEQUENCE public.milestones_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.milestones_id_seq OWNER TO focusflow;

--
-- Name: milestones_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: focusflow
--

ALTER SEQUENCE public.milestones_id_seq OWNED BY public.milestones.id;


--
-- Name: time_records; Type: TABLE; Schema: public; Owner: focusflow
--

CREATE TABLE public.time_records (
    id bigint NOT NULL,
    goal_id bigint NOT NULL,
    duration_minutes integer NOT NULL,
    note character varying(255),
    started_at timestamp without time zone,
    ended_at timestamp without time zone,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    CONSTRAINT chk_time_records_duration CHECK ((duration_minutes > 0)),
    CONSTRAINT chk_time_records_time CHECK (((started_at IS NULL) OR (ended_at IS NULL) OR (ended_at >= started_at)))
);


ALTER TABLE public.time_records OWNER TO focusflow;

--
-- Name: time_records_id_seq; Type: SEQUENCE; Schema: public; Owner: focusflow
--

CREATE SEQUENCE public.time_records_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.time_records_id_seq OWNER TO focusflow;

--
-- Name: time_records_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: focusflow
--

ALTER SEQUENCE public.time_records_id_seq OWNED BY public.time_records.id;


--
-- Name: goal_categories id; Type: DEFAULT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.goal_categories ALTER COLUMN id SET DEFAULT nextval('public.goal_categories_id_seq'::regclass);


--
-- Name: goals id; Type: DEFAULT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.goals ALTER COLUMN id SET DEFAULT nextval('public.goals_id_seq'::regclass);


--
-- Name: milestones id; Type: DEFAULT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.milestones ALTER COLUMN id SET DEFAULT nextval('public.milestones_id_seq'::regclass);


--
-- Name: time_records id; Type: DEFAULT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.time_records ALTER COLUMN id SET DEFAULT nextval('public.time_records_id_seq'::regclass);


--
-- Data for Name: goal_categories; Type: TABLE DATA; Schema: public; Owner: focusflow
--

COPY public.goal_categories (id, name, created_at) FROM stdin;
1	學習	2026-12-09 09:08:48.639236
2	工作	2026-12-09 09:08:48.639236
3	健康	2026-12-09 09:08:48.639236
4	興趣	2026-12-09 09:08:48.639236
\.


--
-- Data for Name: goals; Type: TABLE DATA; Schema: public; Owner: focusflow
--

COPY public.goals (id, title, priority, created_at, category_id) FROM stdin;
3	每天練習 Java 30 分鐘	1	2026-12-09 15:14:56.071546	1
4	學習 Flutter	1	2026-12-10 16:05:05.66833	1
1	三個月內學會 Spring Boot	1	2026-12-07 06:07:30.521618	3
5	練習 Java Spring Boot	1	2026-12-10 16:18:02.800904	1
6	練習 Java Spring Boot	1	2026-12-10 16:20:56.083408	1
\.


--
-- Data for Name: milestones; Type: TABLE DATA; Schema: public; Owner: focusflow
--

COPY public.milestones (id, goal_id, title, weight, created_at, completed) FROM stdin;
2	6	學習 Java 基礎	30	2026-12-14 15:51:12.479958	t
3	6	學習 Java 基礎	40	2026-12-14 16:22:31.2367	f
\.


--
-- Data for Name: time_records; Type: TABLE DATA; Schema: public; Owner: focusflow
--

COPY public.time_records (id, goal_id, duration_minutes, note, started_at, ended_at, created_at) FROM stdin;
1	6	30	練習 Java Spring Boot	\N	\N	2026-12-16 17:38:59.478748
\.


--
-- Name: goal_categories_id_seq; Type: SEQUENCE SET; Schema: public; Owner: focusflow
--

SELECT pg_catalog.setval('public.goal_categories_id_seq', 4, true);


--
-- Name: goals_id_seq; Type: SEQUENCE SET; Schema: public; Owner: focusflow
--

SELECT pg_catalog.setval('public.goals_id_seq', 6, true);


--
-- Name: milestones_id_seq; Type: SEQUENCE SET; Schema: public; Owner: focusflow
--

SELECT pg_catalog.setval('public.milestones_id_seq', 3, true);


--
-- Name: time_records_id_seq; Type: SEQUENCE SET; Schema: public; Owner: focusflow
--

SELECT pg_catalog.setval('public.time_records_id_seq', 1, true);


--
-- Name: goal_categories goal_categories_name_key; Type: CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.goal_categories
    ADD CONSTRAINT goal_categories_name_key UNIQUE (name);


--
-- Name: goal_categories goal_categories_pkey; Type: CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.goal_categories
    ADD CONSTRAINT goal_categories_pkey PRIMARY KEY (id);


--
-- Name: goals goals_pkey; Type: CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.goals
    ADD CONSTRAINT goals_pkey PRIMARY KEY (id);


--
-- Name: milestones milestones_pkey; Type: CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.milestones
    ADD CONSTRAINT milestones_pkey PRIMARY KEY (id);


--
-- Name: time_records time_records_pkey; Type: CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.time_records
    ADD CONSTRAINT time_records_pkey PRIMARY KEY (id);


--
-- Name: idx_goals_category_id; Type: INDEX; Schema: public; Owner: focusflow
--

CREATE INDEX idx_goals_category_id ON public.goals USING btree (category_id);


--
-- Name: idx_milestones_goal_id; Type: INDEX; Schema: public; Owner: focusflow
--

CREATE INDEX idx_milestones_goal_id ON public.milestones USING btree (goal_id);


--
-- Name: idx_time_records_goal_id; Type: INDEX; Schema: public; Owner: focusflow
--

CREATE INDEX idx_time_records_goal_id ON public.time_records USING btree (goal_id);


--
-- Name: goals fk_goals_category; Type: FK CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.goals
    ADD CONSTRAINT fk_goals_category FOREIGN KEY (category_id) REFERENCES public.goal_categories(id);


--
-- Name: milestones fk_milestones_goal; Type: FK CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.milestones
    ADD CONSTRAINT fk_milestones_goal FOREIGN KEY (goal_id) REFERENCES public.goals(id) ON DELETE CASCADE;


--
-- Name: time_records fk_time_records_goal; Type: FK CONSTRAINT; Schema: public; Owner: focusflow
--

ALTER TABLE ONLY public.time_records
    ADD CONSTRAINT fk_time_records_goal FOREIGN KEY (goal_id) REFERENCES public.goals(id) ON DELETE CASCADE;


--
-- PostgreSQL database dump complete
--

COMMIT;

\unrestrict Mwmh6O24Q0RYKsQkZmdSVGD9SFcdzJA8kq7J2RS3RPdbutkBd4QCjgZOxcQxfdU

