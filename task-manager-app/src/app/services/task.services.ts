

import { Injectable } from '@angular/core';
import { Task } from './task.model'; 

@Injectable({
  providedIn: 'root'
})
export class TaskService {
  private apiUrl = 'http://localhost:8080/api/tasks';

  constructor() {}

  private getAuthToken(): string | null {
    
    return 'your-jwt-token-here';
  }

  async getAllTasks(): Promise<Task[]> {
    const token = this.getAuthToken();
    if (!token) {
      throw new Error('No authentication token found.');
    }

    const response = await fetch(this.apiUrl, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}` 
      }
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    return await response.json();
  }

  async createTask(taskDto: Omit<Task, 'taskId' | 'createdAt' | 'userId'>): Promise<Task> {
    const token = this.getAuthToken();
    if (!token) {
      throw new Error('No authentication token found.');
    }

    const response = await fetch(this.apiUrl, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify(taskDto),
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    return await response.json();
  }

  async getTaskById(id: number): Promise<Task | null> {
    const token = this.getAuthToken();
    if (!token) {
      throw new Error('No authentication token found.');
    }

    const response = await fetch(`${this.apiUrl}/${id}`, {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`
      }
    });
    
    if (response.status === 404) {
      return null;
    }
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    return await response.json();
  }

  async updateTask(id: number, taskDto: Omit<Task, 'taskId' | 'createdAt' | 'userId'>): Promise<Task> {
    const token = this.getAuthToken();
    if (!token) {
      throw new Error('No authentication token found.');
    }

    const response = await fetch(`${this.apiUrl}/${id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify(taskDto),
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    return await response.json();
  }

  async deleteTask(id: number): Promise<void> {
    const token = this.getAuthToken();
    if (!token) {
      throw new Error('No authentication token found.');
    }

    const response = await fetch(`${this.apiUrl}/${id}`, {
      method: 'DELETE',
      headers: {
        'Authorization': `Bearer ${token}`
      }
    });
    
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
  }
}
