import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    stages: [
        { duration: '10s', target: 200 },  // 10 saniyede 200 eşzamanlı kullanıcıya çık
        { duration: '30s', target: 1000 }, // 30 saniye boyunca 1000 kullanıcıya kadar yüklen[cite: 1]
        { duration: '10s', target: 0 },    // Yavaşça testi bitir[cite: 1]
    ],
};

export default function () {
    // Spring Boot endpoint'in[cite: 1]
    const url = 'http://localhost:8080/api/concerts'; 
    
    const payload = JSON.stringify({
        name: 'Test Concert',
        capacity: 100,
        price: 100,
        availableTickets: 100
    });

    const params = {
        headers: {
            'Content-Type': 'application/json',
        },
    };

    const res = http.post(url, payload, params);
    
    // Spring Boot'tan 200 OK dönüp dönmediğini kontrol et[cite: 1]
    check(res, {
        'status is 201': (r) => r.status === 201,
    });

    sleep(0.1); // İstekler arasına çok küçük bir nefes alma süresi[cite: 1]
}
