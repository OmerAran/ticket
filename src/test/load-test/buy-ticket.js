import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    stages: [
        { duration: '10s', target: 200 },  
        { duration: '30s', target: 1000 }, 
        { duration: '10s', target: 0 },    
    ],
};

export default function () {
    // DİKKAT: Artık konser oluşturmuyoruz, bilet satın alma endpoint'ine vuruyoruz!
    const url = 'http://localhost:8080/api/tickets'; // Bilet alma endpoint'in hangisiyse
    
    const payload = JSON.stringify({
        concertId: 1, // Herkes 1 ID'li konsere yükleniyor
        userId: `${Math.floor(Math.random() * 20) + 1}`
    });

    const params = {
        headers: {
            'Content-Type': 'application/json',
        },
    };

    const res = http.post(url, payload, params);
    
    // Spring Boot'tan gelen başarı durumunu kontrol et (Genelde 200 veya 201 olur)
    check(res, {
        'status is 201': (r) => r.status === 201 || r.status === 200,
    });

    sleep(0.1); 
}
