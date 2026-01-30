package org.example.service;


import org.example.model.Escuadron;
import org.example.model.Heroe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class ConexionService {

    @Autowired
    RestTemplate restTemplate;

    private static final String POSTGRES_BASE_URL_HEROES = "http://localhost:8082/postgres/heroe";
    private static final String POSTGRES_BASE_URL_ESCUADRONES = "http://localhost:8082/postgres/escuadron";

    //========================== HEROES =========================//

    public List<Heroe> getAllHeroes() {
        try{
            String url = POSTGRES_BASE_URL_HEROES + "/listarTodos";
            ResponseEntity<List<Heroe>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Heroe>>(){}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e){
            System.out.println("Error al obtener los heroes: " + e.getStatusCode() + " - " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Heroe getHeroeById(Long id) {
        try{
            String url = POSTGRES_BASE_URL_HEROES + "/obtenerPorId/" + id;
            ResponseEntity<Heroe> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    Heroe.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e){
            System.out.println("Error al obtener el heroe: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public Heroe getHeroeByAlias(String alias) {
        try {
            String url = POSTGRES_BASE_URL_HEROES + "/obtenerPorAlias/" + alias;
            ResponseEntity<Heroe> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    Heroe.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener el heroe: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public Heroe crearHeroe(Heroe heroe) {
        try {
            String url = POSTGRES_BASE_URL_HEROES + "/crearHeroe";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Heroe> request = new HttpEntity<>(heroe, headers);

            ResponseEntity<Heroe> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Heroe.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al crear el heroe: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public Heroe actualizarHeroe(Long id, Heroe heroe) {
        try {
            String url = POSTGRES_BASE_URL_HEROES + "/actualizarHeroe/" + id;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Heroe> request = new HttpEntity<>(heroe, headers);

            ResponseEntity<Heroe> response = restTemplate.exchange(
                    url, HttpMethod.PUT, request, Heroe.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al actualizar el heroe: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public boolean eliminarHeroe(Long id) {
        try {
            String url = POSTGRES_BASE_URL_HEROES + "/eliminarHeroe/" + id;
            restTemplate.exchange(
                    url, HttpMethod.DELETE, null, Void.class
            );
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Error al eliminar el heroe: " + e.getStatusCode() + " - " + e.getMessage());
            return false;
        }
    }

    //========================== ESCUADRONES =========================//

    public List<Escuadron> getAllEscuadrones() {
        try{
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/listarTodos";
            ResponseEntity<List<Escuadron>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Escuadron>>(){}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e){
            System.out.println("Error al obtener los escuadrones: " + e.getStatusCode() + " - " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Escuadron getEscuadronById(Long id) {
        try {
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/obtenerPorId/" + id;
            ResponseEntity<Escuadron> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    Escuadron.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener el escuadron: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public List<Escuadron> getEscuadronByName(String nombreEquipo) {
        try {
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/obtenerPorName/" + nombreEquipo;
            ResponseEntity<List<Escuadron>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Escuadron>>() {}
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener el escuadron: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public Escuadron crearEscuadron(Escuadron escuadron) {
        try {
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/crearEscuadron";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Escuadron> request = new HttpEntity<>(escuadron, headers);

            ResponseEntity<Escuadron> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Escuadron.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al crear el escuadron: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public Escuadron actualizarEscuadron(Long id, Escuadron escuadron) {
        try {
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/actualizarEscuadron/" + id;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Escuadron> request = new HttpEntity<>(escuadron, headers);

            ResponseEntity<Escuadron> response = restTemplate.exchange(
                    url, HttpMethod.PUT, request, Escuadron.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al actualizar el escuadron: " + e.getStatusCode() + " - " + e.getMessage());
            return null;
        }
    }

    public boolean eliminarEscuadron(Long id) {
        try {
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/eliminarEscuadron/" + id;
            restTemplate.exchange(
                    url, HttpMethod.DELETE, null, Void.class
            );
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Error al eliminar el escuadron: " + e.getStatusCode() + " - " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarTodosEscuadrones() {
        try {
            String url = POSTGRES_BASE_URL_ESCUADRONES + "/eliminarTodosEscuadrones";
            restTemplate.exchange(
                    url, HttpMethod.DELETE, null, Void.class
            );
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Error al eliminar los escuadrones: " + e.getStatusCode() + " - " + e.getMessage());
            return false;
        }
    }
}
