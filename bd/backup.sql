--
-- PostgreSQL database dump
--

\restrict zv3uKwgz5EeqHGVPVp6fwCJ9wHOp3Mza50WR5HxRLRL2hUn5nexRRJ8DNk9vIwV

-- Dumped from database version 16.14 (Ubuntu 16.14-0ubuntu0.24.04.1)
-- Dumped by pg_dump version 16.14 (Ubuntu 16.14-0ubuntu0.24.04.1)

-- Started on 2026-07-08 10:46:17 -05

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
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
-- TOC entry 222 (class 1259 OID 49263)
-- Name: administradores; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.administradores (
    id bigint NOT NULL,
    nombre character varying NOT NULL,
    correo character varying NOT NULL,
    clave character varying NOT NULL,
    activo boolean DEFAULT true
);


ALTER TABLE public.administradores OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 49262)
-- Name: administradores_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.administradores ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.administradores_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 220 (class 1259 OID 49242)
-- Name: cita; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.cita (
    id bigint NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    id_usuario bigint NOT NULL,
    id_medico bigint NOT NULL,
    fecha timestamp without time zone DEFAULT (now() AT TIME ZONE 'utc'::text),
    estado character varying DEFAULT 'PENDIENTE'::character varying
);


ALTER TABLE public.cita OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 49241)
-- Name: cita_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.cita ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.cita_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 216 (class 1259 OID 49215)
-- Name: doctores; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.doctores (
    id bigint NOT NULL,
    especialidad character varying DEFAULT '''general''::character varying'::character varying NOT NULL,
    nombre character varying DEFAULT 'Desconocido'::character varying NOT NULL,
    correo character varying NOT NULL,
    activo boolean DEFAULT true,
    clave text[] NOT NULL
);


ALTER TABLE public.doctores OWNER TO postgres;

--
-- TOC entry 215 (class 1259 OID 49214)
-- Name: doctores_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.doctores ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.doctores_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 218 (class 1259 OID 49229)
-- Name: pacientes; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.pacientes (
    id bigint NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    nombre text NOT NULL,
    correo text NOT NULL,
    clave text NOT NULL,
    activo boolean DEFAULT true
);


ALTER TABLE public.pacientes OWNER TO postgres;

--
-- TOC entry 217 (class 1259 OID 49228)
-- Name: pacientes_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.pacientes ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.pacientes_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 3521 (class 0 OID 49263)
-- Dependencies: 222
-- Data for Name: administradores; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.administradores (id, nombre, correo, clave, activo) FROM stdin;
\.


--
-- TOC entry 3519 (class 0 OID 49242)
-- Dependencies: 220
-- Data for Name: cita; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.cita (id, created_at, id_usuario, id_medico, fecha, estado) FROM stdin;
\.


--
-- TOC entry 3515 (class 0 OID 49215)
-- Dependencies: 216
-- Data for Name: doctores; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.doctores (id, especialidad, nombre, correo, activo, clave) FROM stdin;
\.


--
-- TOC entry 3517 (class 0 OID 49229)
-- Dependencies: 218
-- Data for Name: pacientes; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.pacientes (id, created_at, nombre, correo, clave, activo) FROM stdin;
\.


--
-- TOC entry 3527 (class 0 OID 0)
-- Dependencies: 221
-- Name: administradores_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.administradores_id_seq', 1, false);


--
-- TOC entry 3528 (class 0 OID 0)
-- Dependencies: 219
-- Name: cita_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.cita_id_seq', 1, false);


--
-- TOC entry 3529 (class 0 OID 0)
-- Dependencies: 215
-- Name: doctores_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.doctores_id_seq', 1, false);


--
-- TOC entry 3530 (class 0 OID 0)
-- Dependencies: 217
-- Name: pacientes_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.pacientes_id_seq', 1, false);


--
-- TOC entry 3364 (class 2606 OID 49273)
-- Name: administradores administradores_correo_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.administradores
    ADD CONSTRAINT administradores_correo_key UNIQUE (correo);


--
-- TOC entry 3366 (class 2606 OID 49271)
-- Name: administradores administradores_nombre_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.administradores
    ADD CONSTRAINT administradores_nombre_key UNIQUE (nombre);


--
-- TOC entry 3368 (class 2606 OID 49269)
-- Name: administradores administradores_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.administradores
    ADD CONSTRAINT administradores_pkey PRIMARY KEY (id);


--
-- TOC entry 3362 (class 2606 OID 49251)
-- Name: cita cita_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT cita_pkey PRIMARY KEY (id, id_usuario, id_medico);


--
-- TOC entry 3350 (class 2606 OID 49227)
-- Name: doctores doctores_correo_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.doctores
    ADD CONSTRAINT doctores_correo_key UNIQUE (correo);


--
-- TOC entry 3352 (class 2606 OID 49225)
-- Name: doctores doctores_nombre_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.doctores
    ADD CONSTRAINT doctores_nombre_key UNIQUE (nombre);


--
-- TOC entry 3354 (class 2606 OID 49223)
-- Name: doctores doctores_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.doctores
    ADD CONSTRAINT doctores_pkey PRIMARY KEY (id);


--
-- TOC entry 3356 (class 2606 OID 49240)
-- Name: pacientes pacientes_correo_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pacientes
    ADD CONSTRAINT pacientes_correo_key UNIQUE (correo);


--
-- TOC entry 3358 (class 2606 OID 49238)
-- Name: pacientes pacientes_nombre_usuario_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pacientes
    ADD CONSTRAINT pacientes_nombre_usuario_key UNIQUE (nombre);


--
-- TOC entry 3360 (class 2606 OID 49236)
-- Name: pacientes pacientes_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pacientes
    ADD CONSTRAINT pacientes_pkey PRIMARY KEY (id);


--
-- TOC entry 3369 (class 2606 OID 49252)
-- Name: cita playlist_id_cancion_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT playlist_id_cancion_fkey FOREIGN KEY (id_medico) REFERENCES public.doctores(id);


--
-- TOC entry 3370 (class 2606 OID 49257)
-- Name: cita playlist_id_usuario_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT playlist_id_usuario_fkey FOREIGN KEY (id_usuario) REFERENCES public.pacientes(id);


-- Completed on 2026-07-08 10:46:17 -05

--
-- PostgreSQL database dump complete
--

\unrestrict zv3uKwgz5EeqHGVPVp6fwCJ9wHOp3Mza50WR5HxRLRL2hUn5nexRRJ8DNk9vIwV

